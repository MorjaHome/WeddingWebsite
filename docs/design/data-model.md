# Data Model

The data is stored in PostgreSQL → [ADR-0003](../adr/0003-use-postgresql-as-database.md), and the schema is created
with Flyway migrations → [ADR-0004](../adr/0004-use-flyway-for-database-migrations.md). Files (media and assets) are
stored in the S3-compatible object storage → [ADR-0005](../adr/0005-use-garage-as-object-storage.md). The database
only holds their keys and metadata.

The backend accesses the tables via JPA with Hibernate. Flyway creates and changes the schema, Hibernate only maps the
entities to the tables and validates at startup that both match →
[Code Conventions](../conventions/code-conventions.md#entities).

## Conventions

The naming rules for tables, columns and constraints are defined in the
[Code Conventions](../conventions/code-conventions.md#database-and-migrations). In addition:

- Every table has the columns `id` (UUID), `created_at` and `updated_at`. They are not repeated below.
- Enumerations are stored as text with a `CHECK` constraint, e.g. `ck_question_type`.
- Ordered lists have a column `position` (integer, starting at 0).
- Settings of the hosts → WW-SET-002 are stored per feature in a table with exactly one row, e.g. `media_setting`.
  Settings of the operator → WW-SET-001 are not stored in the database.
- Secrets (passwords, Discord webhooks) are stored encrypted in columns ending with `_encrypted`.
- Tokens of links (edit, upload and gallery links) are random values with at least 128 bits →
  [Code Conventions](../conventions/code-conventions.md#security). They are stored in plain text, as the hosts
  retrieve them, e.g. to send an edit link or to print a QR code.
- `jsonb` is only used where the structure varies between entries: the fields of content blocks.

## Overview

```mermaid
erDiagram
    event ||--o{ question : has
    event ||--o{ response : has
    event ||--o{ content_block : has
    event ||--o| wishlist : has
    event ||--o{ faq_entry : has
    event ||--o{ upload_link : has
    event ||--o{ message : receives
    question ||--o{ question_option : offers
    question |o--o{ question : "depends on"
    response ||--|{ guest : covers
    response ||--o{ answer : contains
    guest |o--o{ answer : "answers for"
    question ||--o{ answer : "is answered by"
    answer ||--o{ answer_option : selects
    wishlist ||--o{ wishlist_item : contains
    asset |o--o{ wishlist_item : illustrates
    upload_link ||--o{ media_file : receives
    gallery_link ||--o{ gallery_link_upload_link : shows
    upload_link ||--o{ gallery_link_upload_link : "is shown in"
```

## Tables

### Package `event`

| Table   | Columns                                                                                                                                                                                          | Notes                                                                                 |
| ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------- |
| `event` | `name`, `hosts`, `date`, `time` (null), `location` (null), `time_zone` (IANA name, e.g. `Europe/Berlin`), `default_language` (`de`, `en`), `response_deadline` (date, null), `current` (boolean) | The partial unique index `uq_event_current` ensures that at most one event is current |

### Package `rsvp`

| Table                       | Columns                                                                                                                                                                                                                                                                                                               | Notes                                                                                                                                                                                                         |
| --------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `question`                  | `event_id`, `text`, `type` (`TEXT`, `YES_NO`, `SINGLE_CHOICE`, `MULTIPLE_CHOICE`, `NUMBER`), `scope` (`PER_GUEST`, `PER_RESPONSE`), `asked_for` (`ATTENDING`, `NOT_ATTENDING`, `BOTH`), `required`, `active`, `position`, `max_length` (null), `min_value` (null), `max_value` (null), `condition_question_id` (null) | The limits are only used for the matching types. If a condition is set, the options for which it is met are stored in `question_condition_option`                                                             |
| `question_option`           | `question_id`, `text`, `position`                                                                                                                                                                                                                                                                                     | Options of choice questions. Yes/no questions are stored like single choice questions with the two fixed options "yes" and "no", so that conditions, answers and statistics work the same way for all of them |
| `question_condition_option` | `question_id`, `question_option_id`                                                                                                                                                                                                                                                                                   | Options of the condition question for which the condition is met                                                                                                                                              |
| `response`                  | `event_id`, `edit_token`, `email` (null), `language`                                                                                                                                                                                                                                                                  | `uq_response_edit_token`                                                                                                                                                                                      |
| `guest`                     | `response_id`, `name`, `attending`, `position`                                                                                                                                                                                                                                                                        | At least one per response, checked by the service                                                                                                                                                             |
| `answer`                    | `response_id`, `guest_id` (null for questions per response), `question_id`, `question_text`, `value_text` (null), `value_number` (null)                                                                                                                                                                               | `question_text` keeps the text as it was shown → WW-RSVP-005. `value_text` is used for text questions, `value_number` for number questions, `answer_option` for all other types                               |
| `answer_option`             | `answer_id`, `question_option_id`, `option_text`                                                                                                                                                                                                                                                                      | Selected options of yes/no and choice questions. `option_text` keeps the text as it was shown                                                                                                                 |

### Packages `content` and `asset`

| Table           | Columns                                                                                                                                     | Notes                                                                                                                                                                                                                             |
| --------------- | ------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `content_block` | `event_id`, `type` (`TITLE_IMAGE`, `KEY_FACTS`, `TEXT`, `SCHEDULE`, `IMAGE`, `COUNTDOWN`, `LOCATION`), `position`, `hidden`, `data` (jsonb) | `data` holds the fields of the block type, e.g. the entries of a schedule or the locations of a location block → WW-LAND-004. The partial unique index `uq_content_block_key_facts` allows one key facts block per event          |
| `asset`         | `storage_key`, `content_type`, `size_bytes`, `alt_text`                                                                                     | The image itself is stored in the object storage. Content blocks reference assets by their ID in `data`, without a foreign key, so assets are not deleted directly. A background job removes assets that are no longer referenced |

### Packages `wishlist` and `faq`

| Table           | Columns                                                                                                              | Notes         |
| --------------- | -------------------------------------------------------------------------------------------------------------------- | ------------- |
| `wishlist`      | `event_id`, `active`, `introduction`                                                                                 | One per event |
| `wishlist_item` | `wishlist_id`, `title`, `description` (null), `asset_id` (null), `link` (null), `price` (null), `position`, `hidden` |               |
| `faq_entry`     | `event_id`, `question`, `answer`, `position`, `hidden`                                                               |               |

### Packages `media` and `gallery`

| Table                      | Columns                                                                                                                                                                                                                                                                                                                                                       | Notes                                                                                                            |
| -------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------- |
| `upload_link`              | `event_id`, `name`, `token`, `active`                                                                                                                                                                                                                                                                                                                         | `uq_upload_link_token`                                                                                           |
| `media_file`               | `upload_link_id`, `uploader_name` (null), `content_type`, `size_bytes`, `sha256`, `original_key` (null), `processed_key` (null), `preview_key` (null), `captured_at` (null), `width` (null), `height` (null), `duration_seconds` (null), `scan_status` (`PENDING`, `CLEAN`, `QUARANTINED`), `scan_finding` (null), `released`, `pending_alert_sent`, `hidden` | `original_key` is removed after processing → WW-MEDIA-007. `idx_media_file_sha256` speeds up the duplicate check |
| `media_setting`            | `max_file_size_bytes`, `jpeg_allowed`, `png_allowed`, `mp4_allowed`, `mov_allowed`, `warning_threshold_percent`, `pending_alert_after_minutes`, `storage_warning_sent`                                                                                                                                                                                        | One row                                                                                                          |
| `gallery_link`             | `name`, `token`, `active`                                                                                                                                                                                                                                                                                                                                     | `uq_gallery_link_token`                                                                                          |
| `gallery_link_upload_link` | `gallery_link_id`, `upload_link_id`                                                                                                                                                                                                                                                                                                                           | `uq_gallery_link_upload_link`                                                                                    |

Unfinished uploads are managed by the tus implementation and only become a `media_file` when they are completed →
[ADR-0006](../adr/0006-upload-guest-media-via-tus-through-backend.md).

### Package `notification`

| Table                         | Columns                                                                                                                                                                                                                                | Notes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ----------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `notification_recipient`      | `channel` (`EMAIL`, `DISCORD`), `alert`, `email` (null), `webhook_url_encrypted` (null), `webhook_name` (null)                                                                                                                         | `alert` marks the recipients of the alert channel. `webhook_name` is shown instead of the webhook, which is never shown again → WW-NOTIFY-001                                                                                                                                                                                                                                                                                                                                                        |
| `notification_frequency`      | `channel`, `type` (`RESPONSE`, `UPLOAD`, `GENERAL_REQUEST`), `frequency` (`OFF`, `IMMEDIATELY`, `DAILY`, `WEEKLY`, `MONTHLY`)                                                                                                          | `uq_notification_frequency_channel_type`                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `notification_setting`        | `language`, `summary_time`, `summary_weekday`, `summary_month_day`, `retry_count`, `smtp_host` (null), `smtp_port` (null), `smtp_username` (null), `smtp_password_encrypted` (null), `sender_address` (null)                           | One row                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `notification_retry_interval` | `position`, `minutes`                                                                                                                                                                                                                  | One row per retry → WW-SET-002                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `notification_delivery`       | `kind` (`NOTIFICATION`, `SUMMARY`, `ALERT`, `CONFIRMATION`, `TEST`), `notification_recipient_id` (null), `email` (null), `subject`, `body`, `status` (`PENDING`, `FAILED`), `attempts`, `next_attempt_at` (null), `last_error` (null)  | Every message is stored before it is sent → WW-NOTIFY-006. It is deleted when it was sent or when a failed message was acknowledged. Messages to the hosts reference their recipient instead of copying the address, so that Discord webhooks are only stored encrypted; they are deleted together with their recipient. Only confirmation e-mails to users store the address of the user in `email`. Failed messages are listed with the channel and the e-mail address, but never with the webhook |
| `notification_activity`       | `event_id`, `type` (`RESPONSE_SUBMITTED`, `RESPONSE_CHANGED`, `MEDIA_UPLOADED`, `MEDIA_QUARANTINED`, `MEDIA_PENDING_TOO_LONG`, `STORAGE_WARNING`, `UPLOAD_REJECTED_STORAGE_FULL`, `GENERAL_REQUEST`, `PRIVACY_REQUEST`), `occurred_at` | Every event that is notified, without personal data → WW-NOTIFY-004. Events without an event of their own (e.g. storage warnings) belong to the current event. Kept permanently, also when the data is deleted                                                                                                                                                                                                                                                                                       |
| `summary_state`               | `channel`, `type`, `event_id`, `period_end`                                                                                                                                                                                            | End of the last summarized period per channel, type and event                                                                                                                                                                                                                                                                                                                                                                                                                                        |

### Package `access`

| Table            | Columns                   | Notes                                                          |
| ---------------- | ------------------------- | -------------------------------------------------------------- |
| `access_link`    | `name`, `token`, `active` | `uq_access_link_token`. Not assigned to an event → WW-PAGE-006 |
| `access_setting` | `protection_enabled`      | One row, `true` by default → WW-SET-002                        |

### Packages `message`, `legal` and `auth`

| Table               | Columns                                                                                                                                                    | Notes                                                                                                                                                   |
| ------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `message`           | `event_id`, `type` (`GENERAL`, `PRIVACY_ACCESS`, `PRIVACY_CORRECTION`, `PRIVACY_DELETION`), `name` (null), `email` (null), `text` (null), `done_at` (null) | Handled privacy requests are deleted three years after `done_at` → WW-CONTACT-004                                                                       |
| `legal_information` | `legal_notice` (null), `controller_name` (null), `controller_address` (null), `controller_email` (null), `retention` (null), `further_information` (null)  | One row. The fields stay empty until the hosts fill them → WW-LEGAL-003                                                                                 |
| `host_account`      | `username`, `password_hash`, `password_changed_at`, `failed_attempts`, `locked_until` (null)                                                               | `uq_host_account_username`. `password_changed_at` ends sessions that were started before the password was changed → [Flows](flows.md#login-and-session) |

## Not Stored in the Database

- **Sessions of the hosts** are held in the memory of the application, so the hosts have to log in again after a
  restart. Storing them in the database with Spring Session is a possible extension.
- **Files** are stored in the object storage, see above.
- **Operator settings** are part of the configuration → WW-SET-001.
