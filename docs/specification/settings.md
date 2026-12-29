# Settings

This file is the single source of all settings of the website, together with their default values and allowed
values. Other files of the specification refer to it instead of naming values themselves. The terms setting, default
value and allowed values are defined in the [glossary](glossary.md).

**Default Values:** A new installation starts with the default values of all settings.

**Allowed Values:** A setting only accepts its allowed values. In the host area, another value is rejected with a
message stating the allowed values. An invalid value of the operator prevents the website from starting, and the
invalid setting is named in the log.

**Effect:** Changes of the hosts take effect as soon as they are saved.

---

### WW-SET-001: Operator Settings

The operator configures the following settings when running the website on the server. They cannot be changed in the
host area.

| Setting                                       | Default    | Allowed values                                                                            | Used by                                                                                                                    |
| --------------------------------------------- | ---------- | ----------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------- |
| Failed login attempts before the lock         | 5          | A whole number of at least 1                                                              | [WW-HOST-002](host-area.md#ww-host-002-login-protection)                                                                   |
| Duration of the login lock                    | 15 minutes | A whole number of minutes, at least 1                                                     | [WW-HOST-002](host-area.md#ww-host-002-login-protection)                                                                   |
| Session timeout without activity              | 30 minutes | A whole number of minutes, at least 15                                                    | [WW-HOST-003](host-area.md#ww-host-003-session-timeout)                                                                    |
| Submissions per origin within the spam period | 5          | 0, or a whole number of at least 1. 0 means that the number of submissions is not limited | [WW-RSVP-008](rsvp.md#ww-rsvp-008-spam-protection), [WW-CONTACT-004](contact.md#ww-contact-004-contact-form-for-the-hosts) |
| Spam period                                   | 10 minutes | A whole number of minutes, at least 1                                                     | [WW-RSVP-008](rsvp.md#ww-rsvp-008-spam-protection), [WW-CONTACT-004](contact.md#ww-contact-004-contact-form-for-the-hosts) |
| Storage space for media                       | 100 GB     | A whole number of GB, at least 1                                                          | [WW-MEDIA-011](media.md#ww-media-011-storage)                                                                              |

---

### WW-SET-002: Host Settings

The hosts configure the following settings in the host area. The column "Menu item" names where the setting is found
→ [WW-HOST-005](host-area.md#ww-host-005-structure).

| Menu item     | Setting                                                       | Default                                                                                   | Allowed values                                                                                           | Used by                                                                                                             |
| ------------- | ------------------------------------------------------------- | ----------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------- |
| Access        | Access protection                                             | On                                                                                        | On, off                                                                                                  | [WW-PAGE-006](page-structure.md#ww-page-006-access-links)                                                           |
| Event         | Response deadline                                             | Not defined, so the date of the event is the response deadline                            | Not defined, or a date up to the date of the event                                                       | [WW-RSVP-007](rsvp.md#ww-rsvp-007-response-deadline)                                                                |
| Content       | Wish list activation for a new event                          | Deactivated                                                                               | Activated, deactivated                                                                                   | [WW-WISH-001](wishlist.md#ww-wish-001-wish-list)                                                                    |
| Media         | Maximum size of a media file                                  | 2 GB                                                                                      | 1 MB to 10 GB                                                                                            | [WW-MEDIA-003](media.md#ww-media-003-supported-formats-and-limits)                                                  |
| Media         | Allowed formats                                               | All supported formats (JPEG, PNG, MP4, MOV)                                               | At least one of the supported formats                                                                    | [WW-MEDIA-003](media.md#ww-media-003-supported-formats-and-limits)                                                  |
| Media         | Storage warning threshold                                     | 80 % of the storage space                                                                 | 0 to 100 %. 0 means that no warning is sent, 100 that the warning is sent when the storage space is full | [WW-MEDIA-011](media.md#ww-media-011-storage)                                                                       |
| Media         | Alert for files pending after                                 | 24 hours                                                                                  | 1 to 60 minutes, or a whole number of hours of at least 1                                                | [WW-MEDIA-006](media.md#ww-media-006-malware-scan-and-quarantine)                                                   |
| Notifications | Mail server                                                   | Not configured, so no e-mails are sent and the e-mail field of the RSVP form is not shown | Not configured, or server, port, user name, password and sender address                                  | [WW-NOTIFY-001](notifications.md#ww-notify-001-notification-channels), [WW-RSVP-001](rsvp.md#ww-rsvp-001-rsvp-form) |
| Notifications | Language of the notifications                                 | The default language of the first event                                                   | German, English                                                                                          | [WW-NOTIFY-001](notifications.md#ww-notify-001-notification-channels)                                               |
| Notifications | Frequency of new and changed responses, per channel           | Immediately                                                                               | Off, immediately, daily, weekly, monthly                                                                 | [WW-NOTIFY-003](notifications.md#ww-notify-003-events-and-frequency)                                                |
| Notifications | Frequency of uploaded media, per channel                      | Daily                                                                                     | Off, daily, weekly, monthly                                                                              | [WW-NOTIFY-003](notifications.md#ww-notify-003-events-and-frequency)                                                |
| Notifications | Frequency of general requests to the hosts, per channel       | Immediately                                                                               | Off, immediately, daily, weekly, monthly                                                                 | [WW-NOTIFY-003](notifications.md#ww-notify-003-events-and-frequency)                                                |
| Notifications | Time of day of summaries                                      | 08:00 in the time zone of the event of the summary                                        | Every quarter of an hour from 00:00 to 23:45                                                             | [WW-NOTIFY-004](notifications.md#ww-notify-004-summaries)                                                           |
| Notifications | Day of the week of weekly summaries                           | Monday                                                                                    | Monday to Sunday                                                                                         | [WW-NOTIFY-004](notifications.md#ww-notify-004-summaries)                                                           |
| Notifications | Day of the month of monthly summaries                         | 1                                                                                         | 1 to 31                                                                                                  | [WW-NOTIFY-004](notifications.md#ww-notify-004-summaries)                                                           |
| Notifications | Number of retries                                             | 5                                                                                         | 0 to 5                                                                                                   | [WW-NOTIFY-006](notifications.md#ww-notify-006-delivery-and-failures)                                               |
| Notifications | Interval before each retry, counted from the previous attempt | 1st retry: 1 minute, 2nd: 5 minutes, 3rd: 30 minutes, 4th: 3 hours, 5th: 24 hours         | A whole number of minutes of at least 1 for each retry                                                   | [WW-NOTIFY-006](notifications.md#ww-notify-006-delivery-and-failures)                                               |
