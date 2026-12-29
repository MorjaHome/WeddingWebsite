# General Principles

The following principles apply to the whole application. Requirements never deviate from them. If a requirement
needs a different behavior, the principle itself is changed.

## Principles

**Roles:**

| Role     | Description                                                                                                           |
| -------- | --------------------------------------------------------------------------------------------------------------------- |
| User     | Uses the public part of the website without an account. Users are not identified.                                     |
| Host     | Organizes the event, e.g. the couple, logs in to the host area and maintains the content and settings of the website. |
| Operator | Runs the website on a server and configures it outside of the host area.                                              |

**No User Accounts:** Users never need an account or a personal code. Functions that would require identifying a
user (e.g. reserving a wish list item) are not offered. Access to a specific response is only possible via its
edit link. The public website is opened via an access link, which is shared by all guests who receive the same
invitation and does not identify a user → WW-PAGE-006.

**Languages:** The user interface, including the host area, is available in German and English. The default
language is defined per event → WW-HOST-004. Users and hosts can switch the language at any time without losing their
input. Content maintained by the host is not
translated and is shown in the language it was written in.

**Events:** The website always relates to exactly one current event. Events take place one after another →
WW-HOST-004.

**Time Zone:** All dates and times of an event are shown and evaluated in the time zone of this event → WW-HOST-004.

**Devices:** All functions of the website can be used on smartphones, tablets and computers.

**Search Engines:** The website is not meant to be found via search engines. Every page asks search engines not to
index it, and the website excludes all crawlers. Links to other websites do not pass the address of the page, as it
may contain an access link → WW-PAGE-006.

**Long Lists:** Lists that can grow long, e.g. the responses, the media files and the messages in the host area and
the files of a gallery, are shown page by page. The user moves between the pages and selects how many entries a page
shows: 20, 50 or 100, with 20 as default. The selection is not stored, so a list opened again shows 20 entries. The
navigation between the pages is only shown if there is more than one page.

**Reordering:** Wherever entries are put in an order, e.g. content blocks, questions, wish list items and FAQ
entries, they can be moved by drag and drop and with buttons that move an entry up or down, so that the order can also
be changed with the keyboard and with a screen reader.

**Data Minimization:** Only data that is needed for a function is collected from users. Personal data of users and
guests is never passed on to third parties.

**No Tracking:** The website does not use analytics or tracking services and does not load content from third parties,
e.g. fonts are delivered by the website itself and maps are not embedded. It only stores entries in the browser that
are necessary for its functions → WW-LEGAL-004.

**External Links:** Links entered by the hosts that lead to other websites (e.g. in the wish list, the FAQ or text
blocks) are always opened in a new tab. Before such a link is opened, a notice shows the domain of the target website
and asks the user to confirm leaving the website. No information about the user is passed to the target website.

**Deletion:** Every deletion has to be confirmed (Shared UI Texts: Confirm deletion).

**Unsaved Changes:** Wherever unsaved changes can be lost, e.g. when leaving a page with a changed form, the user or
host is asked to confirm it first (Shared UI Texts: Unsaved changes).

**Concurrent Changes:** If several hosts change the same data at the same time, the change saved last applies.

**New Versions:** If the website changes in a way that the page a user or host has opened no longer works with it, a
notice asks them to reload the page. Only updates with incompatible changes show the notice. It can also be shown on
pages that are not affected by the change, which is accepted as such updates are rare. The notice does not force the
reload, so that a form can be completed first. If the page is reloaded, the input of forms is kept in the browser and
restored afterwards, as far as the fields still exist. Passwords, webhooks and other secrets are never stored in the
browser and have to be entered again. Files selected for an upload cannot be restored and have to be selected again.

**System Invariants:** The following statements always hold true:

- A submitted or edited response is stored before anyone is notified about it.
- A response always covers at least one guest, and every guest is either attending or not attending.
- Each edit link refers to exactly one response.
- Once the first event has been created, there is always exactly one current event. A past event only becomes the
  current event again if its date has not passed.
- The landing page always shows the name of the current event and exactly one key facts block.
- Every response and every question belongs to exactly one event.
- The response deadline of an event is never after the date of the event.
- An inactive question is never shown as an editable question in the RSVP form.
- A question with answers is never deleted.
- A question never depends on itself, directly or via other questions.
- Notifications never contain personal data of users or guests.
- An upload link can only be active if the alert channel has at least one recipient and the required privacy
  information of the hosts is filled.
- The RSVP form is only available if the alert channel has at least one recipient and the required privacy
  information of the hosts is filled.
- The alert channel has at least one recipient while responses or uploaded files are stored.
- Privacy requests can only be sent while the alert channel has at least one recipient.
- The base legal notice and the base privacy policy are always shown.
- Only files with the scan status clean are processed, shown in galleries or included in downloads for users.
- Hidden files are never shown in galleries or included in downloads for users.
- Location data of uploaded files is never delivered to users and never stored beyond the unprocessed original of
  a pending or quarantined file.

**Scope:** This specification describes the intended target state of the WeddingWebsite. Hosting, operation and
backups of the server are outside the scope of the application.

**Shared UI Texts:** The following texts appear in several places and are identical in all occurrences. Users are
addressed informally ("du" in German). Placeholders are written in braces, buttons in italics.

| Context                      | German                                                                                                                                      | English                                                                                                                              |
| ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------ |
| Page not found, invalid link | Diese Seite gibt es leider nicht. · _Zur Startseite_                                                                                        | Unfortunately, this page does not exist. · _To the landing page_                                                                     |
| Unexpected error             | Etwas ist schiefgelaufen. Bitte versuche es später erneut.                                                                                  | Something went wrong. Please try again later.                                                                                        |
| Required field not filled    | Bitte fülle dieses Feld aus.                                                                                                                | Please fill in this field.                                                                                                           |
| Invalid e-mail address       | Bitte gib eine gültige E-Mail-Adresse ein.                                                                                                  | Please enter a valid e-mail address.                                                                                                 |
| Too many requests            | Zu viele Anfragen. Bitte versuche es in ein paar Minuten erneut.                                                                            | Too many requests. Please try again in a few minutes.                                                                                |
| Saved                        | Gespeichert.                                                                                                                                | Saved.                                                                                                                               |
| Confirm deletion             | Möchtest du „{name}“ wirklich löschen? Das kann nicht rückgängig gemacht werden. · _Löschen_ · _Abbrechen_                                  | Do you really want to delete "{name}"? This cannot be undone. · _Delete_ · _Cancel_                                                  |
| Unsaved changes              | Du hast ungespeicherte Änderungen. Möchtest du die Seite trotzdem verlassen?                                                                | You have unsaved changes. Do you want to leave the page anyway?                                                                      |
| Response deadline passed     | Die Frist für Rückmeldungen ist abgelaufen. Für Änderungen wende dich bitte über das Kontaktformular an die Hosts. · _Hosts kontaktieren_   | The response deadline has passed. Please contact the hosts via the contact form for changes. · _Contact the hosts_                   |
| RSVP not available yet       | Rückmeldungen sind noch nicht möglich.                                                                                                      | Responses are not possible yet.                                                                                                      |
| Upload link deactivated      | Uploads sind gerade nicht möglich.                                                                                                          | Uploads are currently not possible.                                                                                                  |
| Gallery link deactivated     | Die Galerie ist noch nicht verfügbar.                                                                                                       | The gallery is not available yet.                                                                                                    |
| Website being set up         | Diese Seite wird gerade eingerichtet.                                                                                                       | This website is being set up.                                                                                                        |
| Access link required         | Diese Seite ist nur über deine Einladung erreichbar. Bitte nutze den QR-Code oder den Link aus deiner Einladung oder frag die Hosts danach. | This website can only be opened via your invitation. Please use the QR code or the link of your invitation, or ask the hosts for it. |
| New version                  | Es gibt eine neue Version dieser Seite. Bitte lade sie neu. · _Neu laden_                                                                   | A new version of this website is available. Please reload it. · _Reload_                                                             |
| External link                | Du verlässt diese Seite und gehst zu {domain}. · _Weiter_ · _Abbrechen_                                                                     | You are leaving this website and going to {domain}. · _Continue_ · _Cancel_                                                          |
| Session expiring (host area) | Du wirst in {minutes} Minuten abgemeldet. · _Angemeldet bleiben_                                                                            | You will be logged out in {minutes} minutes. · _Stay logged in_                                                                      |

---

## Reference Flows

### RSVP Submission Flow

Illustrates the submission of a response, from opening the RSVP form to the notification of the host.

> **Reference Flow: RSVP Submission Flow**
>
> 1. A user opens the RSVP page.
>
> **Branch A — Response deadline has passed:** A.1. A notice is shown instead of the form → WW-RSVP-007
>
> **Branch B — Response deadline has not passed:** B.1. The form is shown → WW-RSVP-001
>
> 2. The user enters all guests of the response and marks for each guest whether they attend → WW-RSVP-001
> 3. The questions matching the attendance of the guests and the answers given so far are shown and answered →
>    WW-RSVP-002, WW-RSVP-004
> 4. The user optionally enters an e-mail address and submits the form.
>
> **Branch C — Submission identified as spam:** C.1. The submission is rejected → WW-RSVP-008
>
> **Branch D — Validation fails:** D.1. Invalid fields are marked and the user can correct them → WW-RSVP-005
>
> **Branch E — Validation succeeds:** E.1. The response is stored and assigned an edit link → WW-RSVP-005
> E.2. The user sees a confirmation → WW-RSVP-005 E.3. The host is notified according to the
> notification settings → WW-NOTIFY-003
>
> **Branch E.3.a — E-mail address provided:** A confirmation e-mail with a summary and the edit link is sent →
> WW-RSVP-005
>
> **Branch E.3.b — No e-mail address provided:** No e-mail is sent. The edit link can be retrieved by the
> host → WW-RSVP-010

### RSVP Edit Flow

Illustrates the editing of a response via its edit link.

> **Reference Flow: RSVP Edit Flow**
>
> 1. A user opens the edit link of a response, received by e-mail or from the host → WW-RSVP-005,
>    WW-RSVP-010
>
> **Branch A — Response deadline has passed:** A.1. The response is shown read-only with a notice to contact the
> hosts → WW-RSVP-006
>
> **Branch B — Response deadline has not passed:** B.1. The response is shown in the form with the currently active
> questions. Answers to deactivated questions are shown read-only → WW-RSVP-006
>
> 2. The user changes guests, attendance, answers or the e-mail address and submits the form → WW-RSVP-006
>
> **Branch C — Validation fails:** C.1. Invalid fields are marked and the user can correct them → WW-RSVP-005
>
> **Branch D — Validation succeeds:** D.1. The changes are stored → WW-RSVP-006 D.2. The host is notified
> about the change according to the notification settings → WW-NOTIFY-003
>
> **Branch D.2.a — E-mail address present:** A new confirmation e-mail with a summary and the edit link is sent →
> WW-RSVP-006

### Notification Flow

Illustrates how an event is notified, from its occurrence to a delivered or failed notification.

> **Reference Flow: Notification Flow**
>
> 1. An event occurs and is stored, e.g. a new response or a malware finding → WW-NOTIFY-006
>
> **Branch A — Alert (e.g. malware finding):** A.1. A notification is sent immediately to all recipients of the
> alert channel → WW-NOTIFY-005
>
> **Branch B — Other event:** B.1. For each channel, the frequency configured for the event is evaluated →
> WW-NOTIFY-003
>
> **Branch B.1.a — Off:** No notification is sent via this channel.
>
> **Branch B.1.b — Immediately:** A notification is sent via this channel → WW-NOTIFY-002
>
> **Branch B.1.c — Daily, weekly or monthly:** The event is included in the next summary of this channel →
> WW-NOTIFY-004
>
> 2. Sending a notification fails.
>
> **Branch C — Retries left:** C.1. Sending is retried after the configured interval → WW-NOTIFY-006
>
> **Branch D — No retries left:** D.1. The notification is listed as failed in the host area, where it
> can be sent again or acknowledged → WW-NOTIFY-006

### Media Upload Flow

Illustrates the upload of a file, from opening an upload link to the file being shown in a gallery.

> **Reference Flow: Media Upload Flow**
>
> 1. A user opens an upload link → WW-MEDIA-001
>
> **Branch A — Upload link inactive or invalid:** A.1. A notice is shown that uploads are not possible →
> WW-MEDIA-001
>
> **Branch B — Upload link active:** B.1. The information text and the consent checkbox are shown → WW-MEDIA-002
>
> 2. The user confirms the consent, optionally enters a name and selects files → WW-MEDIA-002
> 3. Each file is checked for its format and size → WW-MEDIA-003
>
> **Branch C — Format or size not allowed:** C.1. The file is rejected with a message → WW-MEDIA-003
>
> **Branch D — File already exists:** D.1. The user decides to skip the file or to upload it anyway → WW-MEDIA-005
>
> 4. The file is uploaded. An interrupted upload is resumed → WW-MEDIA-004
> 5. The file is scanned for malware in the background → WW-MEDIA-006
>
> **Branch E — Malware found:** E.1. The file is quarantined and the hosts are notified → WW-MEDIA-006,
> WW-NOTIFY-005
>
> **Branch F — File is clean:** F.1. Location data is removed and previews are generated → WW-MEDIA-006,
> WW-MEDIA-007
> F.2. The file is shown in every active gallery link that contains its upload link and in which it is not
> hidden → WW-MEDIA-009, WW-MEDIA-010

---

## Open Points

Open points have to be resolved before the affected requirements are implemented.

### Spec To Dos

| Topic | Status |
| ----- | ------ |

### External To Dos

| Topic                                                                                                                                                                   | Status     |
| ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------- |
| Move `.well-known/security.txt` into the public folder of the frontend, so that it is delivered by the website, when the frontend skeleton is created (WW-CONTACT-003). | To be done |

---

## Extension Potential

Ideas that may be specified and implemented later. They are not part of the current target state.

| Idea                                   | Description                                                                                                                                                                                                                                                                                                                                                                                                   |
| -------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Regular expressions for text questions | The host defines a regular expression and an error message that the answer to a text question has to match (WW-RSVP-003).                                                                                                                                                                                                                                                                                     |
| User management                        | Hosts manage host accounts themselves with roles (e.g. owner and host), invitation links and links to reset passwords (WW-HOST-001).                                                                                                                                                                                                                                                                          |
| External user management               | Host accounts are managed by an external identity provider, e.g. via OpenID Connect, so that the website does not store passwords (WW-HOST-001).                                                                                                                                                                                                                                                              |
| Two-factor authentication              | Hosts confirm their login with a second factor, e.g. an authenticator app (WW-HOST-001).                                                                                                                                                                                                                                                                                                                      |
| Archiving events                       | Past events and their data can be archived (WW-HOST-004).                                                                                                                                                                                                                                                                                                                                                     |
| Change log                             | The host area records which host changed what and when.                                                                                                                                                                                                                                                                                                                                                       |
| Drafts of the landing page             | Changes of the landing page can be saved as a draft and published later (WW-LAND-006).                                                                                                                                                                                                                                                                                                                        |
| Further content block types            | Additional block types for the landing page, e.g. for a dress code or accommodation (WW-LAND-002).                                                                                                                                                                                                                                                                                                            |
| Selectable themes                      | A component library that supports several themes, from which the hosts can choose (WW-LAND-001).                                                                                                                                                                                                                                                                                                              |
| Categories for the wish list           | Wish list items can be grouped into categories (WW-WISH-002).                                                                                                                                                                                                                                                                                                                                                 |
| Categories for the FAQ                 | FAQ entries can be grouped into categories (WW-FAQ-001).                                                                                                                                                                                                                                                                                                                                                      |
| Verification of external links         | External links are checked for safety by a service when they are saved and regularly afterwards. Links that could not be verified are opened only after a warning (General Principles: External Links).                                                                                                                                                                                                       |
| Embedded map with consent              | The location block shows an embedded map of a third party, which is only loaded after the user agreed to it, e.g. via a "Load map" button. The consent is stored in the browser and can be withdrawn. Requires an exception from the principle No Tracking. Alternative to "Static map image", only one of the two is implemented; which one has to be decided (WW-LAND-004).                                 |
| Static map image                       | When the hosts save the location block, the website generates a static map image of the address once, e.g. from OpenStreetMap with attribution, and delivers it itself, so that no data of users is transferred to third parties. Alternative to "Embedded map with consent", only one of the two is implemented; which one has to be decided (WW-LAND-004).                                                  |
| Operator area                          | A protected area in which the operator administers the installation, e.g. the host accounts and the operator settings, instead of using commands and environment variables (WW-HOST-001, WW-SET-001).                                                                                                                                                                                                         |
| Backups                                | The website creates backups of its data (database and files) and can restore them, e.g. as an archive that the operator downloads.                                                                                                                                                                                                                                                                            |
| Technical users                        | The operator creates technical users with which other websites use the API of the host area, e.g. to show the responses or the statistics in another application. The public API can already be used without login. The operator passes the access data to the operator of the other website. Once implemented, an incompatible change of the API is also a breaking change of the website.                   |
| Activity chart                         | The activity statistics are additionally shown as a chart (WW-HOST-007).                                                                                                                                                                                                                                                                                                                                      |
| Contact service of the developers      | A central service operated by the developers receives the messages of a contact form on the contact pages of all installations and transmits them to GitHub, e.g. as discussions and private vulnerability reports, or to another target such as a Discord channel of the developers. The access to these targets stays with the service, so that installations need no access of their own (WW-CONTACT-001). |
| Contact form for the developers        | The contact page offers a form that sends the message by e-mail to an address of the project, via the mail server of the hosts. Security issues are not accepted by e-mail and are still reported privately on GitHub. The message is only stored until it has been sent (WW-CONTACT-001).                                                                                                                    |
| Remembered page size                   | The selected page size of a list is stored in the browser and used again on the next visit (General Principles: Long Lists, WW-LEGAL-004).                                                                                                                                                                                                                                                                    |
| Persistent host sessions               | Sessions of the hosts are kept when the website is restarted, e.g. after an update, so that the hosts do not have to log in again (WW-HOST-003).                                                                                                                                                                                                                                                              |
| Resizable content blocks               | The hosts change the size of content blocks on the landing page by dragging them, including the behavior on small screens (WW-LAND-002).                                                                                                                                                                                                                                                                      |
| XLSX export                            | Responses, statistics and activities can additionally be exported as Excel files (WW-RSVP-010, WW-RSVP-011, WW-HOST-007).                                                                                                                                                                                                                                                                                     |
| Saved export selections                | The hosts save the selection of an export under a name, e.g. "Caterer", and use it again (WW-RSVP-010, WW-RSVP-011).                                                                                                                                                                                                                                                                                          |
| Locations as part of the event         | The locations are maintained once with the event and used by the key facts block, the schedule and the location block, instead of being maintained in the location block (WW-HOST-004, WW-LAND-004).                                                                                                                                                                                                          |
| Content per guest group                | Access links are assigned to guest groups, and content (e.g. locations or schedule entries) is only shown to the groups it is meant for, e.g. the civil ceremony only to the guests invited to it (WW-PAGE-006, WW-LAND-002).                                                                                                                                                                                 |
