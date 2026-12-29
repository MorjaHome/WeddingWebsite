# Building Blocks

The application consists of a Spring Boot backend and an Angular frontend, which are delivered together as one
container image → [ADR-0002](../adr/0002-deliver-spring-boot-and-angular-as-single-image.md). This file describes how
both are divided into building blocks, what each block is responsible for and how the blocks depend on each other.

## Repository Structure

The backend and the frontend are located in separate folders in the root of the repository:

| Folder      | Content                                                                                                                                                                  |
| ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `backend/`  | Spring Boot application, built with Maven → [ADR-0016](../adr/0016-use-maven-as-build-tool-of-backend.md)                                                                |
| `frontend/` | Angular application, built with the Angular CLI and npm → [ADR-0018](../adr/0018-use-npm-as-package-manager.md), [ADR-0019](../adr/0019-use-node-26-lts-for-frontend.md) |

Tools that work on the whole repository, e.g. Prettier, are installed through a `package.json` in the root of the
repository → [ADR-0020](../adr/0020-manage-repository-tools-in-root-package.md).

## Backend

The base package is `de.morjahome.weddingwebsite`. Packages are organized by feature →
[Code Conventions](../conventions/code-conventions.md#backend-java--spring-boot) (Backend).

### Feature Packages

| Package        | Responsibility                                                                                                                                | Requirements                      |
| -------------- | --------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------- |
| `event`        | Events, the current event, reactivation, time zone and default language of an event                                                           | WW-HOST-004                       |
| `rsvp`         | Questions, responses, edit links, response deadline, statistics and export                                                                    | WW-RSVP-001 to 011                |
| `content`      | Content blocks of the landing page, including the key facts block, the locations and the preview                                              | WW-LAND-001 to 004, 006           |
| `asset`        | Images uploaded by the hosts for other features, e.g. the landing page or the wish list                                                       | WW-LAND-005                       |
| `wishlist`     | Wish list and its items                                                                                                                       | WW-WISH-001 to 003                |
| `faq`          | FAQ entries                                                                                                                                   | WW-FAQ-001 to 002                 |
| `media`        | Upload links, resumable uploads, duplicate check, scan status and quarantine, metadata, processing, management of files and storage           | WW-MEDIA-001 to 007, 010, 011     |
| `scan`         | Integration of the malware scanner. It scans a file and returns the result, the scan status is stored by `media`                              | WW-MEDIA-006                      |
| `gallery`      | Gallery links, the gallery and downloads for users                                                                                            | WW-MEDIA-008, 009                 |
| `notification` | Notification channels, alert channel, frequencies, summaries, delivery and retries, also of confirmation e-mails, and the recorded activities | WW-NOTIFY-001 to 006, WW-HOST-007 |
| `message`      | Messages of the contact form for the hosts, general requests and privacy requests                                                             | WW-CONTACT-004                    |
| `access`       | Access links, the access protection and the check of the access token for the public endpoints                                                | WW-PAGE-006                       |
| `legal`        | Legal notice and privacy information of the hosts                                                                                             | WW-LEGAL-001 to 003               |
| `auth`         | Host accounts, login, login protection, session timeout and password change                                                                   | WW-HOST-001 to 003                |

### Supporting Packages

| Package  | Responsibility                                                                                                                                                                                                     |
| -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `common` | Shared building blocks without business logic of a feature, e.g. the central exception handler with `ProblemDetail`, base exceptions, generation of secure tokens and pagination → General Principles (Long Lists) |
| `config` | Spring configuration, security configuration and the `@ConfigurationProperties` of the operator settings → WW-SET-001                                                                                              |

### Dependencies

A feature uses another feature only through its service →
[Code Conventions](../conventions/code-conventions.md#backend-java--spring-boot) (Backend). Dependencies between
features point in one direction only, without cycles. This is checked by architecture tests.

```mermaid
flowchart TD
    rsvp --> event
    rsvp --> legal
    rsvp --> notification
    content --> event
    content --> asset
    wishlist --> event
    wishlist --> asset
    faq --> event
    media --> event
    media --> scan
    media --> legal
    media --> notification
    gallery --> media
    message --> event
    message --> notification
```

**Notification as a lower-level block:** Many features have to notify the hosts, and summaries contain figures of
several features. To avoid cycles, `notification` never depends on a feature:

- Features report what happened by publishing Spring application events within the transaction of their change,
  e.g. `ResponseSubmittedEvent`. `notification` listens to them, records the activity and decides, based on the
  settings, whether and when to notify → [Flows](flows.md#notifications).
- Summaries count the recorded activities. Figures of the current state (e.g. the current number of attending
  guests) are provided by the features through an interface that `notification` defines and the features
  implement, e.g. a `SummaryContributor`.

**Settings:** Each feature stores the host settings it uses → WW-SET-002, e.g. `media` stores the maximum file size
and `notification` stores the retry intervals. The specification bundles all settings only for the overview.

**Background jobs:** Scheduled work is located in the feature it belongs to, e.g. summaries and retries in
`notification`, the rescan of pending files in `media` and the deletion of handled privacy requests in `message`.

## Frontend

Every feature is loaded lazily via its route →
[Code Conventions](../conventions/code-conventions.md#frontend-angular--typescript) (Frontend).

| Folder             | Content                                                                                                                                                                                                                                                                                 |
| ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `core/`            | Application-wide services, interceptors and guards, e.g. the login guard of the host area, the session timeout, the detection of new versions and the storage notice                                                                                                                    |
| `shared/`          | Reusable UI components, e.g. the confirmation dialog, the dialog for external links, the rendering of formatted text, the pagination and the reordering of lists                                                                                                                        |
| `api/`             | The API client generated from the OpenAPI specification → [ADR-0010](../adr/0010-generate-api-client-from-openapi.md). It is not changed by hand                                                                                                                                        |
| `features/public/` | `landing`, `rsvp`, `wishlist`, `faq`, `gallery` (upload page and gallery), `contact` (contact overview, contact page, contact form for the hosts), `legal` (legal notice, privacy policy, accessibility statement), `access` (notice without access link), `error`                      |
| `features/host/`   | `login`, `dashboard` (combines the key figures of several endpoints → WW-HOST-006), `activity`, `event`, `rsvp`, `content` (landing page, wish list, FAQ), `media` (upload links, gallery links, files, quarantine, storage), `notifications`, `messages`, `access`, `legal`, `account` |

### Legal Texts

The base legal notice, the base privacy policy and the accessibility statement are maintained by the developers →
WW-LEGAL-001, 002, 005. They are stored as one Markdown file per text and language in `frontend/src/legal/`, e.g.
`privacy-policy.de.md`, so that they are easy to find and to maintain.

This deviates from the rule that texts are only translated via Transloco keys →
[Code Conventions](../conventions/code-conventions.md#internationalization) (Internationalization). Long texts with
headings and paragraphs are hard to maintain as single keys in the translation files. The information maintained by
the hosts is inserted into the privacy policy via placeholders. How this works is described together with the
technical flows.
