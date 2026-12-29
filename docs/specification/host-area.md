# Host Area

The host area is the protected part of the website, in which the hosts maintain the events, the content and the
settings of the website. The functions of the individual areas (e.g. managing questions or media) are specified in
the respective files.

---

### WW-HOST-001: Access

The host area is not linked on the public website and can only be used after login. Its address is not considered a
security measure.

**Host Accounts:** The host accounts are created and removed by the operator. There is no user management in the
host area.

**Own Password:** Every host can change their own password in the host area.

**Forgotten Password:** A host who forgot their password contacts the operator, who sets a new password.

**Changes by the Operator:** If the operator removes a host account or sets a new password, an active session of the
host ends with the next action of the host. A notice explains that the access was removed or that the password was
changed and the host has to log in again.

---

### WW-HOST-002: Login Protection

After a number of failed login attempts, the affected account is locked for a period of time. The number of attempts and
the period of time are configured by the operator → [WW-SET-001](settings.md#ww-set-001-operator-settings). Every failed
login, also during the lock, shows the same message that the login data is incorrect, so that it cannot be recognized
whether a user name exists, the password was wrong or the account is locked.

---

### WW-HOST-003: Session Timeout

A host is logged out automatically after a period without activity, which is configured by the operator →
[WW-SET-001](settings.md#ww-set-001-operator-settings).

**Activity:** Every interaction of the host with the host area counts as activity, e.g. typing, clicking or opening a
page.

**Warning:** Two minutes before the session expires, a notice is shown with the option to stay logged in. Selecting it
counts as activity and restarts the period.

---

### WW-HOST-004: Events

The website always relates to exactly one current event, e.g. a civil wedding. Several events can take place one
after another, e.g. a civil wedding followed by a church wedding, but never at the same time.

**Event Data:**

| Field             | Required | Description                                                                     |
| ----------------- | -------- | ------------------------------------------------------------------------------- |
| Name              | Yes      | The name of the event, e.g. "Civil Wedding"                                     |
| Hosts             | Yes      | Who hosts the event                                                             |
| Date              | Yes      | The date of the event                                                           |
| Time              | No       | The start time of the event                                                     |
| Location          | No       | The location of the event                                                       |
| Time Zone         | Yes      | The time zone in which all dates and times of the event are shown and evaluated |
| Default Language  | Yes      | The language in which the public website is shown by default, German or English |
| Response Deadline | No       | → [WW-RSVP-007](rsvp.md#ww-rsvp-007-response-deadline)                          |

**Editing:** The hosts can change the data of the current event at any time, e.g. to correct a typo. If the date is
changed to a day before the defined response deadline, the response deadline is set to the date of the event
automatically and the hosts are informed about it → [WW-RSVP-007](rsvp.md#ww-rsvp-007-response-deadline).

**First Event:** As long as no event exists, e.g. after the installation, the hosts are asked to create the first
event when they log in. Until then, the public website only shows a notice that it is being set up.

**New Event:** The hosts can create a new event. The new event starts without data: all fields have to be entered
and it has no questions, no responses, no content blocks of the landing page except for the key facts block →
[WW-LAND-002](landing-page.md#ww-land-002-content-blocks), no wish list items and no FAQ entries. When it is created,
the new event becomes the current event and the previous event becomes a past event. After creating a new event,
a notice reminds the hosts to check the legal notice and the privacy information →
[Legal](legal.md).

**Past Events:** The data, questions and responses of a past event are kept and can be viewed in the host area, but
not changed. Responses of past events can still be deleted, e.g. to handle a
deletion request → [WW-RSVP-010](rsvp.md#ww-rsvp-010-reviewing-responses).

**Reactivation:** The hosts can make a past event the current event again, as long as its date has not passed in its
time zone, e.g. if a new event was created by mistake. The reactivation has to be confirmed. The previous current event
becomes a past event and can be reactivated in the same way. After the date of an event has passed, it can no longer be
reactivated.

> **Example:** After the civil wedding, the hosts create the event "Church Wedding" with its own date and questions.
> The responses to the civil wedding remain available as responses of a past event.

---

### WW-HOST-005: Structure

The host area always shows the name of the current event. Menu items that require the attention of the hosts show a
marker with the number of affected items, e.g. the number of quarantined files.

| Menu Item     | Content                                                                                                                              |
| ------------- | ------------------------------------------------------------------------------------------------------------------------------------ |
| Dashboard     | Key figures of the current event → [WW-HOST-006](#ww-host-006-dashboard)                                                             |
| Activity      | What happened on the website over time → [WW-HOST-007](#ww-host-007-activity-statistics)                                             |
| Event         | Data of the current event, creating a new event, past events → [WW-HOST-004](#ww-host-004-events)                                    |
| RSVP          | Questions, responses and statistics → [RSVP](rsvp.md)                                                                                |
| Content       | Landing page, wish list and FAQ → [Landing Page](landing-page.md), [Wish List](wishlist.md), [FAQ](faq.md)                           |
| Media         | Upload links, gallery links, files, quarantine and storage → [Media](media.md)                                                       |
| Notifications | Channels and events, alert channel and failed notifications → [Notifications](notifications.md)                                      |
| Messages      | General requests and privacy requests in separate overviews → [WW-CONTACT-004](contact.md#ww-contact-004-contact-form-for-the-hosts) |
| Access        | Access links of the public website and the access protection → [WW-PAGE-006](page-structure.md#ww-page-006-access-links)             |
| Legal         | Legal notice and privacy information → [Legal](legal.md)                                                                             |
| Account       | Changing the own password and logging out → [WW-HOST-001](#ww-host-001-access)                                                       |

---

### WW-HOST-006: Dashboard

_Dependencies: [WW-HOST-004](#ww-host-004-events)_

The dashboard is the start page of the host area and shows the key figures of the current event:

- **Responses:** the number of responses, of attending guests and of guests not attending, and the remaining time
  until the response deadline,
- **Media:** the number of uploaded files, and how many of them are pending or quarantined,
- **Storage:** the used storage in relation to the storage space for media and the warning threshold →
  [WW-MEDIA-011](media.md#ww-media-011-storage),
- **Required Actions:** quarantined files, failed notifications, open messages to the hosts, a missing alert channel
  recipient and missing required privacy information, each with a
  link to the corresponding page.

---

### WW-HOST-007: Activity Statistics

_Dependencies: [WW-HOST-004](#ww-host-004-events), [WW-NOTIFY-004](notifications.md#ww-notify-004-summaries)_

The host area shows what happened on the website over time, based on the activities that are recorded for the
notifications → [WW-NOTIFY-004](notifications.md#ww-notify-004-summaries).

**Content:** A table shows per day the number of new and changed responses, uploads, files moved to the quarantine,
files that were pending too long, uploads rejected because the storage was full, storage warnings, general requests
and privacy requests.

**Filter:** The table can be filtered by event and by period. By default, it shows the current event and the last 30
days.

**Export:** The table can be exported as a CSV file with the filters of the view.

**Time Zone:** Days are counted in the time zone of the event → [WW-HOST-004](#ww-host-004-events).

**Retention:** The activities contain no personal data and are kept permanently, also when the data they refer to is
deleted.

> **Example:** On the day of the wedding, the table shows 2 changed responses, 214 uploads and 1 file moved to the
> quarantine.
