# Runtime Environment

This file describes which services the application needs at runtime and how they are connected. It does not describe
the hardware or the hosting: the services can run on any machine that runs containers.

## Services

```mermaid
flowchart LR
    User((Browser)) -->|HTTPS| Proxy[Reverse proxy]
    Proxy --> App[Application]
    App --> DB[(PostgreSQL)]
    App --> Storage[(Object storage)]
    App --> Scanner[Malware scanner]
    App -.-> SMTP[Mail server]
    App -.-> Discord[Discord]
    App -.-> GitHub[GitHub]
```

| Service         | Purpose                                                               | Decision                                                                   |
| --------------- | --------------------------------------------------------------------- | -------------------------------------------------------------------------- |
| Application     | Spring Boot backend with the Angular frontend, one container image    | [ADR-0002](../adr/0002-deliver-spring-boot-and-angular-as-single-image.md) |
| PostgreSQL      | Database                                                              | [ADR-0003](../adr/0003-use-postgresql-as-database.md)                      |
| Object storage  | S3-compatible storage for media and assets, e.g. Garage               | [ADR-0005](../adr/0005-use-garage-as-object-storage.md)                    |
| Malware scanner | ClamAV daemon (`clamd`)                                               | [ADR-0014](../adr/0014-scan-uploaded-media-for-malware.md)                 |
| Reverse proxy   | Terminates HTTPS and forwards requests to the application, e.g. Caddy | –                                                                          |

External services are optional and only used if they are configured → [Configuration](configuration.md):

| Service            | Purpose                                                       |
| ------------------ | ------------------------------------------------------------- |
| Mail server (SMTP) | E-mail notifications and confirmation e-mails → WW-NOTIFY-001 |
| Discord            | Notifications via webhooks → WW-NOTIFY-001                    |

## Network

- The reverse proxy does not write the paths of requests to its access log, as they can contain the token of an
  access link or of another secret link → WW-PAGE-006.
- Only the reverse proxy is reachable from outside. The application, the database, the object storage and the
  malware scanner are only reachable within an internal network.
- The application only accepts forwarded headers (e.g. the address of the user for the spam protection →
  WW-RSVP-008) from the reverse proxy.

## Data

| Data                              | Stored in                                           | Needs a backup                |
| --------------------------------- | --------------------------------------------------- | ----------------------------- |
| Database                          | Volume of PostgreSQL                                | Yes                           |
| Media and assets                  | Volume of the object storage                        | Yes                           |
| Incomplete uploads                | Temporary directory of the application, on a volume | No                            |
| Signatures of the malware scanner | Volume of the malware scanner                       | No, they are downloaded again |

Database and object storage have to be backed up together, as the database references the files in the object
storage. How backups are made is outside of the scope of the application.

## Requirements of the Application

- The application runs as **one instance**. Sessions → [Data Model](data-model.md), background jobs →
  [Flows](flows.md#background-jobs) and incomplete uploads rely on it.
- The containers do not run as root.
- The database user of the application only has the permissions the application needs. Migrations use the owner of
  the database, the running application a user that may only read and write data →
  [ADR-0025](../adr/0025-separate-database-roles-for-migrations-and-runtime.md).
- The application provides a health check at `/actuator/health`, e.g. for monitoring → [API](api.md#other-endpoints).
  The container has no health check yet, as Docker Compose does not restart unhealthy containers →
  [ADR-0024](../adr/0024-build-container-image-with-multi-stage-dockerfile.md).
- The malware scanner holds its signatures in memory and needs about 1 to 1.5 GB of memory →
  [ADR-0014](../adr/0014-scan-uploaded-media-for-malware.md).

## Reference Setup

The [`compose.yaml`](../../compose.yaml) in the root of the repository is the reference for operators. It starts the
application and PostgreSQL with the network and volumes described above and reads its values from a `.env` file,
created from [`.env.example`](../../.env.example). The other services are added together with the features that need
them. The application is only reachable from the server itself, so that a reverse proxy forwards the requests to it.

Local development uses [`backend/compose.yaml`](../../backend/compose.yaml) instead, which only starts PostgreSQL and
makes it reachable from the machine of the developer → [CONTRIBUTING.md](../../CONTRIBUTING.md#local-development).
