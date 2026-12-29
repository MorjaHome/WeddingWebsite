# Notifications

The website notifies the hosts about events, e.g. new responses or uploaded media, via e-mail and Discord. The
host configures the channels, the recipients and how often notifications are sent.

---

### WW-NOTIFY-001: Notification Channels

The website supports two notification channels:

| Channel | Recipients                 |
| ------- | -------------------------- |
| E-mail  | A list of e-mail addresses |
| Discord | A list of Discord webhooks |

**Activation:** A channel is used if its list contains at least one entry. An empty list means that the channel is
not used.

**Configuration:** The host maintains in the host area:

- the recipient e-mail addresses and the Discord webhooks,
- the access data of the mail server used for sending e-mails (server, port, user name, password) and the sender
  address,
- the events and frequencies per channel → [WW-NOTIFY-003](#ww-notify-003-events-and-frequency),
- the language of all notifications.

The default values and allowed values of these settings are defined in
[WW-SET-002](settings.md#ww-set-002-host-settings).

**Secrets:** Passwords and webhooks are stored encrypted and are never shown again after they have been saved, also
not shortened. To change them, the host enters them again.

**Webhook Names:** Every Discord webhook has a name, under which it is shown in the host area. When a webhook is
added, the name is prefilled with the name of the webhook in Discord and can be changed. The password of the mail
server is only shown as saved.

**Test Message:** For each channel, including the alert channel →
[WW-NOTIFY-005](#ww-notify-005-alert-channel), the host can send a test message to check the configuration. The result
of the test is shown immediately.

---

### WW-NOTIFY-002: Notification Content

Notifications never contain personal data of users or guests, as they are delivered via third parties (mail
providers and Discord). A notification contains:

- the kind of event,
- the relevant numbers (e.g. number of new responses),
- a link to the corresponding page of the host area, where the details can be viewed after login.

Notifications are written in the language configured by the host →
[WW-NOTIFY-001](#ww-notify-001-notification-channels).

> **Example:** "New response: 2 guests attending, 1 guest not attending. Details: <link to the response in the
> host area>"

---

### WW-NOTIFY-003: Events and Frequency

_Dependencies: [WW-NOTIFY-004](#ww-notify-004-summaries), [WW-NOTIFY-005](#ww-notify-005-alert-channel)_

For each channel, the host defines how often the following events are notified →
[WW-SET-002](settings.md#ww-set-002-host-settings):

| Event                                                                                                                                       | Available frequencies                    |
| ------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------- |
| New and changed responses → [WW-RSVP-005](rsvp.md#ww-rsvp-005-submitting-a-response), [WW-RSVP-006](rsvp.md#ww-rsvp-006-editing-a-response) | Off, immediately, daily, weekly, monthly |
| Uploaded media → [WW-MEDIA-002](media.md#ww-media-002-upload-page)                                                                          | Off, daily, weekly, monthly              |
| General requests to the hosts → [WW-CONTACT-004](contact.md#ww-contact-004-contact-form-for-the-hosts)                                      | Off, immediately, daily, weekly, monthly |

- **Immediately:** A notification is sent for every single event.
- **Daily, weekly, monthly:** A summary of all events of the period is sent →
  [WW-NOTIFY-004](#ww-notify-004-summaries).

Alerts (e.g. malware findings) are not part of these settings and are always notified via the alert channel →
[WW-NOTIFY-005](#ww-notify-005-alert-channel).

> **Example:** Discord receives a notification immediately for every new or changed response, while the e-mail
> recipients receive a weekly summary of responses and uploads.

---

### WW-NOTIFY-004: Summaries

**Schedule:** The host defines when summaries are sent → [WW-SET-002](settings.md#ww-set-002-host-settings): the time of
day for daily summaries, additionally the day of the week for weekly summaries and the day of the month for monthly
summaries. If the day of the month does not exist in a month, the summary is sent on the last day of that month.

**One Event per Summary:** Every summary relates to exactly one event and only contains what happened in this event,
e.g. the responses of the event or the files uploaded via its upload links. If something happened in several events
within a period, a separate summary is sent for each of them. The schedule of a summary is evaluated in the time zone of
its event → [WW-HOST-004](host-area.md#ww-host-004-events). Messages to the hosts and storage warnings belong to the
event that was current when they occurred.

**Content of a Response Summary:**

- the number of new and of changed responses within the period,
- the current number of attending guests and of guests not attending of the event,
- a link to the responses in the host area.

**Content of an Upload Summary:**

- the number of uploaded files within the period, and how many of them were moved to the quarantine,
- the number of files that were pending too long → [WW-MEDIA-006](media.md#ww-media-006-malware-scan-and-quarantine),
- whether the storage warning threshold was reached, and the number of uploads rejected because the storage was full
  → [WW-MEDIA-011](media.md#ww-media-011-storage),
- a link to the media in the host area.

**Content of a Request Summary:**

- the number of general requests and of privacy requests within the period →
  [WW-CONTACT-004](contact.md#ww-contact-004-contact-form-for-the-hosts),
- a link to the messages in the host area.

Alerts are notified immediately in addition → [WW-NOTIFY-005](#ww-notify-005-alert-channel). The summaries list them
again, so that they give a complete picture of the period.

**Empty Summaries:** If no event occurred within the period, a summary for the current event is sent anyway, stating
that nothing new has happened, so that it is clear that the notifications are working.

---

### WW-NOTIFY-005: Alert Channel

_Dependencies: [WW-NOTIFY-001](#ww-notify-001-notification-channels),
[WW-MEDIA-001](media.md#ww-media-001-upload-links)_

Alerts are events that require the attention of the hosts. They are notified via a separate alert channel,
independent of the other recipients and settings.

**Alerts:**

- malware findings and files that are pending for too long →
  [WW-MEDIA-006](media.md#ww-media-006-malware-scan-and-quarantine),
- storage warnings and rejected uploads due to full storage → [WW-MEDIA-011](media.md#ww-media-011-storage),
- privacy requests → [WW-CONTACT-004](contact.md#ww-contact-004-contact-form-for-the-hosts).

**Recipients:** The alert channel consists of a list of e-mail addresses and a list of Discord webhooks, which are
shown and stored like the other recipients → [WW-NOTIFY-001](#ww-notify-001-notification-channels). Together,
the lists must contain at least one entry as soon as the website processes personal data of users: before the RSVP
form becomes available → [WW-RSVP-001](rsvp.md#ww-rsvp-001-rsvp-form) and before an upload link can be created or
activated → [WW-MEDIA-001](media.md#ww-media-001-upload-links). Privacy requests can only be sent while the alert
channel has a recipient, so that every privacy request is notified →
[WW-CONTACT-004](contact.md#ww-contact-004-contact-form-for-the-hosts).

**Notification:** Alerts are always notified immediately to all recipients of the alert channel. They cannot be
turned off. An alert contains a link to the affected page of the host area (e.g. the quarantine) and no personal
data → [WW-NOTIFY-002](#ww-notify-002-notification-content).

**Removing Recipients:** The last recipient of the alert channel cannot be removed while the RSVP form is available,
an upload link is active, or responses or uploaded files are stored. The attempt fails with an error message that
names the reason. If only active upload links prevent the removal, the message offers to deactivate them directly.

---

### WW-NOTIFY-006: Delivery and Failures

_Dependencies: [WW-NOTIFY-001](#ww-notify-001-notification-channels)_

**Scope:** This requirement also applies to the confirmation e-mails sent to users →
[WW-RSVP-005](rsvp.md#ww-rsvp-005-submitting-a-response). They are only listed in the host area, which is protected,
so the e-mail address of the user may be shown there.

**Delivery:** Notifications are sent in the background, so users never wait for them. An event is always stored
before notifications about it are sent.

**Retries:** If sending a notification fails, it is retried. The host defines the number of retries
and, for each retry, the interval after the previous attempt, so that the intervals can increase →
[WW-SET-002](settings.md#ww-set-002-host-settings).

**Failed Notifications:** A notification that has failed after the last retry is listed in the host area
with the affected channel, the recipient and the reason. The host can send it again or acknowledge it. It
is removed from the list when it has been acknowledged or sent successfully.

> **Example:** With 0 retries, a notification is listed as failed in the host area after the first failed
> attempt.
