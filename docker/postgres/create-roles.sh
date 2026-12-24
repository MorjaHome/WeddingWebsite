#!/bin/sh
# Creates the database roles of the application. The PostgreSQL image runs this script only on the first start, when
# the data directory is still empty, as the superuser defined by POSTGRES_USER.
#
# - The owner role owns the database and its schema. Only Flyway uses it, to run the migrations.
# - The application role may only read and write the data in the tables, but not change the schema.
#
# Tables that the owner role creates later grant the application role access automatically (default privileges), so
# that migrations do not have to grant it.
set -eu

psql --set ON_ERROR_STOP=1 --username "$POSTGRES_USER" --dbname "$POSTGRES_DB" \
    --set database="$POSTGRES_DB" \
    --set owner_user="$DATABASE_OWNER_USER" \
    --set owner_password="$DATABASE_OWNER_PASSWORD" \
    --set app_user="$DATABASE_APP_USER" \
    --set app_password="$DATABASE_APP_PASSWORD" <<'SQL'
CREATE ROLE :"owner_user" LOGIN PASSWORD :'owner_password';
CREATE ROLE :"app_user" LOGIN PASSWORD :'app_password';

-- The owner of the database also owns its schema public (pg_database_owner).
ALTER DATABASE :"database" OWNER TO :"owner_user";
REVOKE ALL ON DATABASE :"database" FROM PUBLIC;
GRANT CONNECT ON DATABASE :"database" TO :"app_user";

GRANT USAGE ON SCHEMA public TO :"app_user";
ALTER DEFAULT PRIVILEGES FOR ROLE :"owner_user" IN SCHEMA public
    GRANT SELECT, INSERT, UPDATE, DELETE ON TABLES TO :"app_user";
ALTER DEFAULT PRIVILEGES FOR ROLE :"owner_user" IN SCHEMA public
    GRANT USAGE, SELECT ON SEQUENCES TO :"app_user";
SQL
