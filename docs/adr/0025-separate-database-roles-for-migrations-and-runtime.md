---
status: accepted
date: 2026-12-24
decision-makers: MoritzRohleder
---

# Separate the database roles for migrations and runtime

## Context and Problem Statement

The official PostgreSQL image creates the user of `POSTGRES_USER` as a superuser. If the application connects with
this user, a vulnerability such as an SQL injection gives an attacker full control over the database server, e.g. to
read other databases or to run commands in the container. The runtime environment requires that the database user
of the application only has the permissions the application needs
([Runtime Environment](../design/runtime.md#requirements-of-the-application)).

Which database users does the application use?

## Decision Drivers

- The application never connects as a superuser.
- The running application should not be able to change or delete the schema.
- The migrations run automatically with Flyway when the application starts
  ([ADR-0004](0004-use-flyway-for-database-migrations.md)).
- New tables should not require granting permissions in every migration.

## Considered Options

- One superuser for everything
- One owner role for migrations and runtime
- Separate roles for migrations and runtime

## Decision Outcome

Chosen option: "Separate roles for migrations and runtime", because it is the common least-privilege setup and only
adds a few lines to the setup of the database.

| Role                              | Permissions                                                                      | Used by                                        |
| --------------------------------- | -------------------------------------------------------------------------------- | ---------------------------------------------- |
| Superuser (`POSTGRES_USER`)       | Everything                                                                       | PostgreSQL itself, never the application       |
| Owner (`DATABASE_OWNER_USER`)     | Owns the database and its schema, changes the schema                             | Flyway (`SPRING_FLYWAY_USER`)                  |
| Application (`DATABASE_APP_USER`) | Reads and writes the data of the tables (`SELECT`, `INSERT`, `UPDATE`, `DELETE`) | The application (`SPRING_DATASOURCE_USERNAME`) |

The script [`docker/postgres/create-roles.sh`](../../docker/postgres/create-roles.sh) creates the roles when the
database is created. Default privileges grant the application role access to every table and sequence that the owner
role creates later, so that migrations do not have to grant it.

### Consequences

- Good, because a vulnerability of the application can neither change the schema nor affect other databases.
- Good, because migrations are written without permissions, as before.
- Bad, because operators maintain three passwords instead of one.
- Bad, because the application still knows the password of the owner role, as Flyway runs when it starts.
- Neutral, because local development and the tests keep using a single user, as they contain no real data.

### Confirmation

The script was checked against PostgreSQL: the application role reads and writes tables created by the owner role,
but cannot create, change or drop tables and cannot create databases. The compose file passes only the owner and the
application role to the application.

## Pros and Cons of the Options

### One superuser for everything

- Good, because it requires no setup.
- Bad, because a vulnerability of the application affects the whole database server.

### One owner role for migrations and runtime

- Good, because it requires only one additional user and is common for small applications.
- Bad, because a vulnerability of the application can still drop or change tables.

### Separate roles for migrations and runtime

- Good, because the running application can only change data.
- Bad, because it requires default privileges and an additional user.

## More Information

- Running the migrations as a separate step before the application starts, e.g. as a short-lived container, would
  remove the password of the owner role from the running application. This is common in orchestrated environments,
  but not needed for a single instance.
- The users and passwords are only applied when the database is created. Changing them later requires changing them
  in the database as well.
