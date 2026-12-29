# Code Conventions

This document defines the conventions for code, tests and project structure. Pull requests are reviewed against
these conventions. Formatting is not part of this document, as it is enforced by tools (see
[Formatting](#formatting)).

Conventions for branches, commit messages, pull requests and the changelog are defined in
[CONTRIBUTING.md](../../CONTRIBUTING.md).

| Table of Contents                                                |
| :--------------------------------------------------------------- |
| [General](#general)                                              |
| [Formatting](#formatting)                                        |
| [License Header](#license-header)                                |
| [Naming](#naming)                                                |
| [Comments and Documentation](#comments-and-documentation)        |
| [Error Handling](#error-handling)                                |
| [Backend (Java / Spring Boot)](#backend-java--spring-boot)       |
| [Frontend (Angular / TypeScript)](#frontend-angular--typescript) |
| [Database and Migrations](#database-and-migrations)              |
| [API](#api)                                                      |
| [Testing](#testing)                                              |
| [Logging](#logging)                                              |
| [Security](#security)                                            |

---

## General

- Code, comments and identifiers are written in **English**. Texts shown to users are maintained in the
  translation files (see [Internationalization](#internationalization)).
- Use existing solutions of the frameworks and libraries before implementing your own.
- Names are chosen so that no additional explanation is necessary.
- If you deliberately deviate from a convention, explain the reason in a comment at that location.

---

## Formatting

Formatting is defined by configuration files in the repository and applied automatically. You may configure your
IDE as you like, the tools ensure a consistent format in the repository.

| Files                                        | Tool                                                                        | Configuration                                                                                  |
| -------------------------------------------- | --------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------- |
| Java                                         | [Spotless](https://github.com/diffplug/spotless) with the Eclipse formatter | [`backend/config/formatter/eclipse-java.xml`](../../backend/config/formatter/eclipse-java.xml) |
| TypeScript, HTML, SCSS, JSON, YAML, Markdown | [Prettier](https://prettier.io/)                                            | Prettier configuration in the root of the repository                                           |
| TypeScript (code quality, license header)    | [ESLint](https://eslint.org/) with `angular-eslint`                         | ESLint configuration of the frontend                                                           |
| All files (IDE settings)                     | [EditorConfig](https://editorconfig.org/)                                   | [`.editorconfig`](../../.editorconfig)                                                         |

The Eclipse formatter is used in the version pinned in [`backend/pom.xml`](../../backend/pom.xml). Its configuration
only contains the deviations from the defaults that Spotless uses. When the version is changed, `./mvnw spotless:apply`
is run and the diff of the formatted code is reviewed.

### Enforcement

- A **pre-commit hook** formats the changed files automatically before each commit and fixes findings of ESLint.
  Findings that cannot be fixed automatically stop the commit. It is installed with `npm install` in the root of the
  repository, see [CONTRIBUTING.md](../../CONTRIBUTING.md#pre-commit-hook).
- The **CI checks** the formatting (`spotless:check`, `prettier --check`, `eslint`) and fails if a file is not
  formatted. Run `./mvnw spotless:apply` or `npm run format` to fix it.

### Rules

| Rule                | Java           | All other files                                 |
| ------------------- | -------------- | ----------------------------------------------- |
| Indentation         | 4 spaces       | Standard of the respective ecosystem (2 spaces) |
| Continuation indent | 8 spaces       | Standard of the respective ecosystem            |
| Line length         | 120 characters | 120 characters                                  |
| Line endings        | LF             | LF                                              |
| Encoding            | UTF-8          | UTF-8                                           |

- Files contain spaces only, no tab characters. The tab key can still be used, the IDE inserts spaces.
- Braces are placed at the end of the line. `if`, `else`, `for`, `while` and `do` always use braces.
- One declaration per line. Assignments and declarations are not aligned in columns.
- Markdown files are hard wrapped at 120 characters.
- Expressions that become too long to read should be simplified (e.g. by extracting variables or methods) instead
  of relying on line wrapping.

### Imports

- Always import single classes. Wildcard imports (`*`) are not used.
- Unused imports are removed.
- Imports are ordered in the following groups, separated by a blank line:
  1. `java.*`, `javax.*`, `jakarta.*`
  2. `org.*`
  3. `com.*`
  4. all other imports
  5. imports of this project (`de.morjahome.*`)
  6. static imports
- The order is configured for IntelliJ IDEA in the [`.editorconfig`](../../.editorconfig) and checked by Spotless
  with the same order.

---

## License Header

Every **Java** and **TypeScript** source file starts with the following license header. Configuration files do not
contain a license header.

```
/*
 * Copyright (C) 2026 The WeddingWebsite Contributors
 *
 * This file is part of WeddingWebsite.
 *
 * WeddingWebsite is free software: you can redistribute it and/or modify it under the terms of the
 * GNU General Public License as published by the Free Software Foundation, either version 3 of the License,
 * or (at your option) any later version.
 *
 * WeddingWebsite is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
 * the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU General Public
 * License for more details.
 *
 * You should have received a copy of the GNU General Public License along with WeddingWebsite.
 * If not, see <https://www.gnu.org/licenses/>.
 */
```

- **The WeddingWebsite Contributors** are all people who contributed to this project, as recorded in the Git
  history. Authors are not listed in the individual files.
- The year is the year the file was created. It may be updated to a range (e.g. `2026-2027`) when the file is
  changed, e.g. using the "Update copyright" option of IntelliJ IDEA. Updating it is not mandatory.
- Spotless checks that every Java file contains the header, ESLint checks it for every TypeScript file.

---

## Naming

### Java

| Element                                               | Convention          | Example                            |
| ----------------------------------------------------- | ------------------- | ---------------------------------- |
| Packages                                              | lowercase           | `de.morjahome.weddingwebsite.rsvp` |
| Classes, interfaces, records, enums                   | `PascalCase`, nouns | `RsvpService`, `FaqEntry`          |
| Methods                                               | `camelCase`, verbs  | `submitResponse()`                 |
| Fields, parameters, local variables (also if `final`) | `camelCase`         | `guestCount`                       |
| Constants (`static final`)                            | `UPPER_SNAKE_CASE`  | `MAX_FILE_SIZE`, `LOGGER`          |
| Enum constants                                        | `UPPER_SNAKE_CASE`  | `SINGLE_CHOICE`                    |

- **Enums** have singular names (`QuestionType`, not `QuestionTypes`), as a variable of the type holds one value.
- **Interfaces** have no `I` prefix. Classes are not suffixed with `Impl` if there is only one implementation.
- **Boolean fields** have no `is` prefix (`attending`, `hidden`). The getter is named `isAttending()`.
- **Exceptions** end with `Exception` (`FaqEntryNotFoundException`).
- **Spring components** end with their role: `…Controller`, `…Service`, `…Repository`, `…Properties`.
- **DTOs** end with `…Request` (sent to the backend) or `…Response` (sent to the frontend).
- **Tests** are named as described in [Testing](#naming-of-tests).

### TypeScript / Angular

- File names follow the naming generated by the Angular CLI (`ng generate`).
- Classes, interfaces and types use `PascalCase`, variables and functions use `camelCase`.

---

## Comments and Documentation

### Comments

- Comments explain **why** something is solved in a certain way, not **what** the code does. If code needs a
  comment to be understood, consider improving the names or the structure first.
- Empty blocks are avoided. If a block is empty on purpose, it contains a comment with the reason.
- Warnings that are not fixed are explained in a comment at their location. `@SuppressWarnings` is used as narrowly
  as possible and always with a reason.

### JavaDoc

JavaDoc is **required** for

- every package, in its `package-info.java`, describing what the package contains,
- every class, interface, record and enum, including nested types and test classes. For a nested type, it also
  explains why the type is nested. For a test class, it describes what is tested, if it is not a single class, and
  what the test needs, e.g. test data or Docker,
- every method, including private methods.

JavaDoc is **not required** for getters and setters without logic, constructors without logic (including the default
constructor that Java adds), `equals`, `hashCode` and `toString`, `@Override` methods that do not change the
documented behavior and test methods, whose name already describes the tested behavior.

If JavaDoc is written

- every parameter, the return value and every thrown exception is tagged and described,
- `@throws` is used instead of `@exception`,
- tags that are no longer valid are removed when the method changes.

`{@code}`, `{@link}` and `@see` are used where they help the reader. `@author`, `@version` and `@since` are not used:
the Git history shows who changed a class and when, and the version is maintained in the `pom.xml` of the backend.

---

## Error Handling

- Catch **specific exceptions**. Generic exceptions (`Exception`, `Throwable`) are only caught as a last resort,
  e.g. in the central exception handler, and with a comment explaining the reason.
- Multi-catch (`catch (AException | BException e)`) is allowed if all exceptions are handled the same way.
- An exception is logged exactly once, where it is handled. Exceptions are not logged and rethrown.
- Business errors are expressed as domain exceptions (e.g. `FaqEntryNotFoundException`) that extend a common base
  class (e.g. `NotFoundException`). The translation into HTTP responses is described in
  [Backend](#error-responses).

---

## Backend (Java / Spring Boot)

### Structure

- The base package is `de.morjahome.weddingwebsite`.
- Packages are organized **by feature**, complemented by `common` for shared building blocks and `config` for the
  configuration.
- A feature package contains its `…Controller`, `…Service`, `…Repository`, entities and a `dto` subpackage.
- **Controllers** contain no business logic and never access repositories directly.
- **Services** contain the business logic and define the transactions (`@Transactional`, read-only operations
  with `readOnly = true`).
- A feature accesses another feature only through its **service**, never through its repository.

### Source File Organization

A Java source file contains the license header, the package statement, the imports and exactly one top-level type.
The members of a class are ordered as follows:

1. static fields
2. instance fields
3. constructors
4. methods, following the **step-down rule**: a private method is placed directly below the first method that
   calls it, so the class can be read from top to bottom
5. `equals`, `hashCode` and `toString`, if needed
6. getters and setters, kept together

### Dependency Injection and Configuration

- Dependencies are injected **via the constructor** and stored in `private final` fields. `@Autowired` is not used
  on fields.
- Configuration values are bound with **`@ConfigurationProperties`** records and validated with `@Validated`.
  `@Value` is not used.
- The current time is obtained from an injected `java.time.Clock`, never from `Instant.now()` without a clock.

### DTOs and Mapping

- DTOs are **Java records**. Entities never leave the service layer, controllers receive and return DTOs only.
- Requests are validated with Jakarta Bean Validation (`@Valid`, `@NotBlank`, …).
- Mapping between entities and DTOs is written by hand, e.g. as a static factory method (`FaqEntryResponse.from(entry)`)
  or a small mapper class. Mapping libraries are not used.
- Lombok is not used.

### Error Responses

- A central `@RestControllerAdvice` translates exceptions into HTTP responses.
- Error responses use **`ProblemDetail`** ([RFC 9457](https://www.rfc-editor.org/rfc/rfc9457)).
- Stack traces and internal details are never returned to the client.

### Types

- Points in time are represented as `Instant` (UTC).
- `Optional` is only used as a return type, never as a field or parameter.
- Methods returning collections never return `null`, but an empty collection.
- Every package is annotated with `@NullMarked` ([JSpecify](https://jspecify.dev/)) in a `package-info.java` in
  `src/main`. Types are therefore not `null` unless they are annotated with `@Nullable`
  (`org.jspecify.annotations.Nullable`).

---

## Frontend (Angular / TypeScript)

### Components and State

- **Standalone components** are used, no `NgModule`s.
- State is held in **signals** (`signal()`, `computed()`). Every value that is displayed and can change is a signal
  (or converted with `toSignal()`). Inputs and outputs use `input()` and `output()`.
- RxJS is used for asynchronous streams, e.g. HTTP requests.
- Templates use the built-in control flow (`@if`, `@for` with `track`, `@switch`).
- Change detection follows the default of the Angular CLI (`OnPush` or zoneless).
- Templates contain no logic. Derived values are defined as `computed()` in the class instead of calling methods
  in the template.
- Manual `subscribe()` calls are avoided (`toSignal()`, `async` pipe). If a subscription is necessary, it is ended
  with `takeUntilDestroyed()`.
- Dependencies are injected with **`inject()`**.

### Structure

- Code is organized by feature:
  - `core/`: application-wide services, interceptors and guards
  - `shared/`: reusable UI components
  - `features/…`: one folder per feature, loaded lazily via the routes
- **Page components** are bound to a route, load data via services and compose UI components.
- **UI components** receive data via `input()`, emit events via `output()` and do not access services.
- The backend is only accessed through the **API client generated from the OpenAPI specification** of the backend.
  It is never called directly with `HttpClient` from components.
- Forms are implemented as **typed reactive forms**.
- UI components are based on **Angular Material**. Its look is adjusted via theming first, before a component is
  replaced by a custom one.

### TypeScript

- TypeScript runs in **strict mode**.
- `any` is not used. Values of unknown type use `unknown` and are checked before use.

### Internationalization

Texts of the user interface are translated with [Transloco](https://jsverse.github.io/transloco/).

- Texts are not written directly into templates or code, but referenced by a key.
- Keys are structured by feature: `<feature>.<name>`, e.g. `rsvp.title`.
- Every key exists in the translation file of every supported language.
- Translations are only used via the `transloco` pipe or `translate()`. Other Transloco features (e.g. scopes) are
  not used, so that a later switch to Angular i18n remains possible.
- Texts are not concatenated. Variable parts are passed as parameters, e.g. `"greeting": "Hallo {{name}}"`.

---

## Database and Migrations

### Naming

- Tables and columns are named in `snake_case`. Table names are singular (`faq_entry`).
- The primary key is named `id` and is a UUID. Foreign keys are named `<table>_id`.
- Timestamps are named `created_at` and `updated_at` and use the type `timestamptz`.
- Boolean columns have no `is` prefix (`attending`, `hidden`).
- Constraints and indexes are named explicitly: `pk_`, `fk_`, `uq_`, `ck_` and `idx_`, followed by the table and
  the column(s), e.g. `uq_upload_link_token`.

### Entities

- Every entity declares its table explicitly with `@Table(name = "…")`.
- `@Column` is only used if the column name differs from the name derived from the field.
- Constraints (e.g. `NOT NULL`) are defined in the migrations, not duplicated in annotations.
- The schema is validated at startup (`spring.jpa.hibernate.ddl-auto=validate`).

### Migrations

Migrations are managed with [Flyway](https://documentation.red-gate.com/flyway).

- Migrations are named `V<number>__<description>.sql` with consecutive numbers and a description in `snake_case`,
  e.g. `V3__add_hidden_to_wishlist_item.sql`.
- Migrations are grouped in one folder per release, e.g. `db/migration/v1.0/`.
- A migration that has been applied is **never changed**. Corrections are made with a new migration.
- A migration contains one logical change.
- Data for local development is stored separately and only applied with the `dev` profile. It contains fictional
  data only.

### Content

- PostgreSQL specific features (e.g. `jsonb`) are only used where they are needed and kept to a minimum.
- The database ensures data integrity itself with `NOT NULL`, foreign keys, `UNIQUE` and `CHECK` constraints.
- `jsonb` is only used for data whose structure varies between entries (e.g. content blocks of different types).
  All other data is stored in regular columns and tables.
- Data that is still referenced by other data is deactivated instead of deleted.

---

## API

### URLs

- All endpoints are located under `/api`. Endpoints of the host area are located under `/api/host`.
- Resources are named as nouns in plural and `kebab-case`, e.g. `/api/wishlist-items`. URLs contain no verbs.
- Actions that do not fit the resource model are modeled as a sub-resource with `POST`, e.g.
  `POST /api/host/upload-links/{id}/regenerate`.
- URLs of the API contain no version. The API has its own version, which is sent in a header with every response and
  is independent of the version of the website.

### Methods and Status Codes

| Method   | Meaning                                                                                                                                 | Success                                |
| -------- | --------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------- |
| `GET`    | Read                                                                                                                                    | `200 OK`                               |
| `POST`   | Create                                                                                                                                  | `201 Created` with a `Location` header |
| `PUT`    | Replace the complete resource                                                                                                           | `200 OK`                               |
| `PATCH`  | Change single fields ([JSON Merge Patch](https://www.rfc-editor.org/rfc/rfc7396)): missing fields stay unchanged, `null` clears a field | `200 OK`                               |
| `DELETE` | Delete                                                                                                                                  | `204 No Content`                       |

| Status                      | Used for                                       |
| --------------------------- | ---------------------------------------------- |
| `400 Bad Request`           | Validation errors                              |
| `401 Unauthorized`          | Not logged in                                  |
| `403 Forbidden`             | Logged in, but not permitted                   |
| `404 Not Found`             | Resource does not exist, or a token is invalid |
| `409 Conflict`              | Conflict with the current state                |
| `413 Payload Too Large`     | Upload too large                               |
| `429 Too Many Requests`     | Rate limit exceeded                            |
| `500 Internal Server Error` | Unexpected errors                              |

### Data Format

- JSON fields are named in `camelCase`.
- Points in time are formatted as ISO 8601 in UTC (`2027-06-12T14:30:00Z`). Enums are represented as strings.
- Errors are always returned as `ProblemDetail`. Validation errors additionally contain the affected fields:
  `"errors": [{ "field": "names", "message": "must not be blank" }]`.

### Pagination

- Lists that are browsed are paginated with the parameters `page`, `size` and `sort`
  (e.g. `?page=0&size=20&sort=createdAt,desc`). The default size is 20, the maximum size 100.
- Paginated responses use the format of Spring Data's `PagedModel`:
  `{ "content": [ … ], "page": { "size": 20, "number": 0, "totalElements": 57, "totalPages": 3 } }`.
- Data that is needed completely to build a form or a page is not paginated.
- How lists are shown page by page (navigation and page sizes) is defined in the specification
  ([General Principles](../specification/general-principles.md#principles), Long Lists). The backend always reads
  them page by page, so that a request never loads the complete list.

### OpenAPI

- Controller method names become the method names of the generated API client and must be meaningful and unique,
  e.g. `getFaqEntries`, `createFaqEntry`.
- Every controller is assigned to a `@Tag`, which results in one service of the generated client.

### Exceptions

The resumable uploads use the [tus protocol](https://tus.io/protocols/resumable-upload), which defines its own
endpoints, methods and headers. These endpoints are excluded from the conventions above.

---

## Testing

### Test Types

All tests run in the IDE and in the CI without additional infrastructure. Integration and end-to-end tests only
require Docker.

| Type                | Scope                                                                                  | Tools                                                              |
| ------------------- | -------------------------------------------------------------------------------------- | ------------------------------------------------------------------ |
| Unit tests          | A single class, dependencies replaced by mocks                                         | JUnit 5, Mockito, AssertJ                                          |
| Slice tests         | One layer with Spring, e.g. controllers with `@WebMvcTest`                             | Spring Test, MockMvc                                               |
| Integration tests   | Several layers with a real database and storage                                        | `@SpringBootTest`, Testcontainers, GreenMail, WireMock, Awaitility |
| Architecture tests  | Structure rules of the [backend](#structure)                                           | ArchUnit                                                           |
| Frontend unit tests | Components and services                                                                | Test runner of the Angular CLI                                     |
| End-to-end tests    | Central user flows in the browser (submitting a response, host login, uploading media) | Playwright                                                         |

### Naming of Tests

Backend:

- Unit and slice test classes end with `Test`, integration test classes with `IT`.
- Test methods are named `should<Result>When<Condition>`, e.g. `shouldRejectResponseWhenDeadlinePassed()`.

Frontend:

- Test files are named `<file>.spec.ts` and placed next to the tested file, as generated by the Angular CLI.
- `describe` is named after the tested class, e.g. `describe('RsvpForm', …)`.
- Tests are named like the test methods of the backend, written as a sentence:
  `it('should <result> when <condition>', …)`, e.g. `it('should disable the button when the form is invalid', …)`.
  If a test has no condition, the condition is omitted, e.g. `it('should create the component', …)`.

### Structure

- Tests follow the **given / when / then** structure, with each part marked by a comment.
- Assertions are written with AssertJ (`assertThat(…)`) in the backend and with `expect(…)` in the frontend.
- A test verifies exactly one behavior. Scenarios with the same logic and the same kind of assertion are combined
  in a **parameterized test**, scenarios with a different behavior get their own test.
- Tests are independent of each other and deterministic: no dependency on the execution order, no external network
  access and no real system time (use a fixed `Clock`).

### Test Data

- Test data is stored completely in **JSON files** under `src/test/resources/testdata/<feature>/` and loaded by a
  helper. This also applies to data inserted into the database in integration tests.
- A file contains the input and the expected result of a scenario. The file name describes the scenario in
  `kebab-case`, e.g. `rsvp/submit/invalid/zero-guests.json`.
- Test data is always fictional.

### Bug Fixes

Every bug fix in the logic gets a test that reproduces the bug. Bugs in texts, styling or configuration as well as
cases that cannot reasonably be tested automatically are excluded. The exception is explained in the pull request.

### Coverage

The test coverage is measured and shown in every pull request by [Codecov](https://about.codecov.io/), together with
the coverage of the changed lines. It is a target, not a requirement that blocks a merge.

| Area     | Target (line coverage) |
| -------- | ---------------------- |
| Backend  | 80 %                   |
| Frontend | 70 %                   |

The coverage includes all code for now. Once the target is enforced, generated code (e.g. the API client),
configuration classes, DTOs without logic and the application's main class are excluded.

---

## Logging

- Logging uses SLF4J with one logger per class: `private static final Logger LOGGER = LoggerFactory.getLogger(…)`.
- Messages use placeholders instead of concatenation: `LOGGER.info("Response {} received", id)`.
- Log levels:

  | Level   | Used for                                                                                       |
  | ------- | ---------------------------------------------------------------------------------------------- |
  | `ERROR` | Someone has to take action                                                                     |
  | `WARN`  | Unexpected, but handled                                                                        |
  | `INFO`  | Important business events, e.g. a response was received, an upload completed, a host logged in |
  | `DEBUG` | Details for development                                                                        |

- **Logs never contain personal data** such as names, e-mail addresses, answers or file names of guests. Log IDs
  instead. Tokens, passwords and other secrets are never logged.
- In production, logs are written in a structured format (JSON).

---

## Security

- Secrets are only provided via environment variables or configuration, never in the code.
- Every input is validated in the backend. Validation in the frontend is for usability only.
- Database queries use JPA or parameters. SQL is never built by string concatenation.
- User input is never rendered as HTML without sanitizing. `innerHTML` with user content and Angular's
  `bypassSecurityTrust…` functions are not used. Markdown maintained in the host area is sanitized when
  rendered.
- Uploaded files are checked by their content, not only by their file extension or the provided MIME type. They are
  stored under random names, file names of guests are never used as paths. Size limits apply.
- Tokens in links (e.g. upload, gallery and edit links) are generated with `SecureRandom` and have at least 128 bits.
- Passwords are only stored as hashes (BCrypt or Argon2). Session cookies are `HttpOnly`, `Secure` and `SameSite`.
  CSRF protection is enabled and the login is rate limited.
- Error responses never reveal internal details (see [Error Responses](#error-responses)).
