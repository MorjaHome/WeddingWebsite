# Architecture Decision Records

This folder contains the architecture decision records (ADRs) of the project. An ADR documents one decision that
shapes the architecture or the way of working, together with its context, the considered options and its
consequences. The format and the rules are defined in [ADR-0001](0001-record-architecture-decisions.md).

## Creating a New Record

1. Copy the [template](0000-adr-template.md) to `NNNN-title-in-kebab-case.md`, using the next free number.
2. Fill in the sections while researching the options and remove the hints of the template. The record keeps the
   status `draft` and can already be merged. If the record supersedes another record, the section "Changes Compared
   to ADR-NNNN" summarizes what changes and why.
3. Add the record to the overview below.
4. Once the record is complete, set the status to `proposed` in a pull request and request a review from the code
   owners of the affected areas. The record is not changed anymore from then on.
5. The code owners set the status to `accepted` or `rejected`. After a rejection, the status can be set back to
   `draft` to revise the record.

The complete workflow is described in [ADR-0001](0001-record-architecture-decisions.md).

## Overview

| Number                                                             | Title                                                                      | Status                                                                   | Date       |
| ------------------------------------------------------------------ | -------------------------------------------------------------------------- | ------------------------------------------------------------------------ | ---------- |
| [0001](0001-record-architecture-decisions.md)                      | Record architecture decisions in MADR format                               | Accepted                                                                 | 2026-12-01 |
| [0002](0002-deliver-spring-boot-and-angular-as-single-image.md)    | Deliver Spring Boot and Angular as a single container image                | Accepted                                                                 | 2026-12-02 |
| [0003](0003-use-postgresql-as-database.md)                         | Use PostgreSQL as database                                                 | Accepted                                                                 | 2026-12-02 |
| [0004](0004-use-flyway-for-database-migrations.md)                 | Use Flyway for database migrations                                         | Accepted                                                                 | 2026-12-02 |
| [0005](0005-use-garage-as-object-storage.md)                       | Use Garage as S3-compatible object storage                                 | Accepted                                                                 | 2026-12-01 |
| [0006](0006-upload-guest-media-via-tus-through-backend.md)         | Upload guest media via tus through the backend                             | Accepted                                                                 | 2026-12-02 |
| [0007](0007-open-website-without-guest-accounts.md)                | Open website without guest accounts                                        | Superseded by [0015](0015-open-website-with-edit-links-for-responses.md) | 2026-12-02 |
| [0008](0008-store-responses-and-notify-via-mail-and-webhook.md)    | Store responses and notify via e-mail and Discord webhook                  | Accepted                                                                 | 2026-12-02 |
| [0009](0009-wish-list-without-reservations.md)                     | Wish list without reservations                                             | Accepted                                                                 | 2026-12-02 |
| [0010](0010-generate-api-client-from-openapi.md)                   | Generate the API client from the OpenAPI specification                     | Accepted                                                                 | 2026-12-02 |
| [0011](0011-use-transloco-for-internationalization.md)             | Use Transloco for internationalization                                     | Accepted                                                                 | 2026-12-02 |
| [0012](0012-use-git-flow-branching-model.md)                       | Use the Git Flow branching model                                           | Accepted                                                                 | 2026-12-02 |
| [0013](0013-enforce-formatting-with-tools.md)                      | Enforce formatting with tools, a pre-commit hook and CI checks             | Accepted                                                                 | 2026-12-02 |
| [0014](0014-scan-uploaded-media-for-malware.md)                    | Scan uploaded media for malware                                            | Accepted                                                                 | 2026-12-02 |
| [0015](0015-open-website-with-edit-links-for-responses.md)         | Open website without guest accounts, with edit links for responses         | Superseded by [0026](0026-protect-public-website-with-access-links.md)   | 2026-12-02 |
| [0016](0016-use-maven-as-build-tool-of-backend.md)                 | Use Maven as the build tool of the backend                                 | Accepted                                                                 | 2026-12-13 |
| [0017](0017-use-java-25-lts-for-backend.md)                        | Use Java 25 LTS for the backend                                            | Accepted                                                                 | 2026-12-13 |
| [0018](0018-use-npm-as-package-manager.md)                         | Use npm as the package manager                                             | Accepted                                                                 | 2026-12-18 |
| [0019](0019-use-node-26-lts-for-frontend.md)                       | Use Node.js 26 LTS for the frontend                                        | Accepted                                                                 | 2026-12-18 |
| [0020](0020-manage-repository-tools-in-root-package.md)            | Manage repository-wide tools in a package of the repository root           | Accepted                                                                 | 2026-12-18 |
| [0021](0021-run-pre-commit-hook-with-husky-and-lint-staged.md)     | Run the pre-commit hook with Husky and lint-staged                         | Accepted                                                                 | 2026-12-20 |
| [0022](0022-show-test-coverage-with-codecov.md)                    | Show the test coverage in pull requests with Codecov                       | Accepted                                                                 | 2026-12-21 |
| [0023](0023-maintain-release-version-in-backend-pom.md)            | Maintain the release version in the `pom.xml` of the backend               | Accepted                                                                 | 2026-12-21 |
| [0024](0024-build-container-image-with-multi-stage-dockerfile.md)  | Build the container image with a multi-stage Dockerfile on Eclipse Temurin | Accepted                                                                 | 2026-12-24 |
| [0025](0025-separate-database-roles-for-migrations-and-runtime.md) | Separate the database roles for migrations and runtime                     | Accepted                                                                 | 2026-12-24 |
| [0026](0026-protect-public-website-with-access-links.md)           | Protect the public website with access links                               | Accepted                                                                 | 2026-12-29 |
