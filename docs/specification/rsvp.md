# RSVP

Users respond to the invitation of the current event with the RSVP form. A response names all guests it covers and
states for each guest whether they attend. Users who provide an e-mail address receive an edit link and can edit
their response until the response deadline. The hosts define additional questions per event and review the
responses in the host area.

Questions and responses always belong to exactly one event → [WW-HOST-004](host-area.md#ww-host-004-events).

---

### WW-RSVP-001: RSVP Form

_Dependencies: [WW-RSVP-002](#ww-rsvp-002-configurable-questions), [WW-RSVP-007](#ww-rsvp-007-response-deadline)_

The RSVP form is part of the public website and can be used by every user without login. It always refers to the
current event → [WW-HOST-004](host-area.md#ww-host-004-events).

**Fields:**

| Field          | Required | Description                                                                                                                                                                                                                                                                                 |
| -------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Guests         | Yes      | All guests the response covers, at least one. For each guest, the name is entered and it is marked whether the guest attends.                                                                                                                                                               |
| E-mail address | No       | One e-mail address for the whole response. If provided, a confirmation with the edit link is sent to it → [WW-RSVP-005](#ww-rsvp-005-submitting-a-response). The field is only shown if a mail server is configured → [WW-NOTIFY-001](notifications.md#ww-notify-001-notification-channels) |

There is no maximum number of guests per response.

**Additional Questions:** Below the fields, the form shows the active questions that apply to the current
attendance of the guests and to the answers given so far, in the order defined by the host →
[WW-RSVP-002](#ww-rsvp-002-configurable-questions), [WW-RSVP-004](#ww-rsvp-004-dependent-questions). The shown
questions are updated immediately when a guest is added or removed, the attendance of a guest changes or an answer
changes.

**Response Deadline:** The response deadline is shown in the form → [WW-RSVP-007](#ww-rsvp-007-response-deadline).

**Availability:** The RSVP form is only available if the alert channel has at least one recipient →
[WW-NOTIFY-005](notifications.md#ww-notify-005-alert-channel), and the required privacy information of the hosts is
filled → [WW-LEGAL-003](legal.md#ww-legal-003-privacy-information-of-the-hosts). Otherwise, users see a notice that
responses are not possible yet.

> **Example:** A family responds for three guests. The parents are marked as attending, the son is marked as not
> attending. The question "Which menu do you choose?" is asked per guest for attending guests and is therefore shown
> for both parents, but not for the son.

---

### WW-RSVP-002: Configurable Questions

_Dependencies: [WW-RSVP-003](#ww-rsvp-003-question-types), [WW-RSVP-004](#ww-rsvp-004-dependent-questions)_

The hosts define additional questions for the RSVP form. Questions belong to the event they were created for. A new
event starts without questions → [WW-HOST-004](host-area.md#ww-host-004-events).

A question has the following properties:

| Property      | Description                                                                                                          |
| ------------- | -------------------------------------------------------------------------------------------------------------------- |
| Text          | The question as shown in the form                                                                                    |
| Question Type | The kind of answer and its limits → [WW-RSVP-003](#ww-rsvp-003-question-types)                                       |
| Options       | The predefined answers in a defined order, only for the types single choice and multiple choice                      |
| Scope         | Whether the question is answered once per guest or once per response                                                 |
| Asked for     | Whether the question is asked for attending guests, for guests not attending, or for both                            |
| Condition     | Optionally, the answer of another question the question depends on → [WW-RSVP-004](#ww-rsvp-004-dependent-questions) |
| Required      | Whether the question has to be answered when it is shown                                                             |
| Order         | The position of the question in the form                                                                             |
| Active        | Whether the question is shown in the form                                                                            |

**Display Rules:**

- A question with the scope **per guest** is shown once for every guest whose attendance matches "Asked for".
- A question with the scope **per response** is shown once if at least one guest of the response matches "Asked
  for".
- A question with a condition is only shown if its condition is met → [WW-RSVP-004](#ww-rsvp-004-dependent-questions).
- A required question is only required where it is shown.

> **Example:** The question "Do you need a parking space?" has the scope per response and is asked for attending
> guests. It is shown once as soon as at least one guest of the response attends.

---

### WW-RSVP-003: Question Types

| Question Type   | Answer                                                                      | Limits defined by the host   |
| --------------- | --------------------------------------------------------------------------- | ---------------------------- |
| Text            | Free text                                                                   | Optional maximum length      |
| Yes/No          | Yes or no                                                                   | –                            |
| Single Choice   | Exactly one of the options                                                  | –                            |
| Multiple Choice | Any number of the options. If the question is required, at least one option | –                            |
| Number          | A whole number of at least 0                                                | Optional minimum and maximum |

An answer outside the defined limits is rejected with a message stating the limits.

---

### WW-RSVP-004: Dependent Questions

_Dependencies: [WW-RSVP-002](#ww-rsvp-002-configurable-questions), [WW-RSVP-003](#ww-rsvp-003-question-types)_

A question can depend on the answer of another question. It is then only shown if the other question has a defined
answer.

**Conditions:**

- A question of the type yes/no can be used as condition. The condition is met for the answer "yes" or for the
  answer "no", as defined by the host.
- A question of the type single choice or multiple choice can be used as condition. The host defines for
  which options the condition is met. The condition is met if at least one of these options is selected.
- Questions of the types text and number cannot be used as condition.

**Scope:** A question with the scope per guest can only depend on a question with the scope per guest and is then
evaluated for the same guest. A question with the scope per response can only depend on a question with the scope
per response.

**Chains:** A question that depends on another question can itself be a condition for further questions. A question
can never depend on itself, directly or via other questions.

**Order:** A dependent question is always placed after the question it depends on.

**Hidden Answers:** If a dependent question is hidden because its condition is no longer met, its answer is
discarded when the response is submitted.

> **Example:** The question "Would you like to contribute to the dinner?" is answered with "no". The dependent
> question "What would you like to contribute?" is therefore not shown.

---

### WW-RSVP-005: Submitting a Response

_Dependencies: [WW-RSVP-001](#ww-rsvp-001-rsvp-form), [WW-RSVP-007](#ww-rsvp-007-response-deadline),
[WW-RSVP-008](#ww-rsvp-008-spam-protection)_

**Validation:** A response can only be submitted if at least one guest is entered, every guest has a name and an
attendance, all shown required questions are answered and all answers match their question type and limits. Invalid
fields are marked in the form with a message describing the problem.

**Event:** Every response belongs to the event that was current when it was submitted, and keeps the name of this
event.

**Storage:** Every submitted response is stored before anyone is notified. A response is never lost because a
notification fails.

**Edit Link:** Every response is assigned an edit link that refers uniquely to this response.

**Confirmation:** After the response has been stored, the user sees a confirmation that the response was received.
If an e-mail address was provided, a confirmation e-mail containing a summary of the response and the edit link is
sent to it. The e-mail is written in the language the user used when submitting the response. If sending fails, it
is retried and listed as failed like a notification →
[WW-NOTIFY-006](notifications.md#ww-notify-006-delivery-and-failures).

**Notification:** The host is notified about every new response according to the notification settings →
[WW-NOTIFY-003](notifications.md#ww-notify-003-events-and-frequency).

**Question Texts:** A response keeps the text of each question as it was shown when the question was answered, so
that later changes of a question do not change the meaning of existing answers.

---

### WW-RSVP-006: Editing a Response

_Dependencies: [WW-RSVP-002](#ww-rsvp-002-configurable-questions),
[WW-RSVP-005](#ww-rsvp-005-submitting-a-response), [WW-RSVP-007](#ww-rsvp-007-response-deadline)_

A user who knows the edit link of a response can edit it as long as the event of the response is the current event
and its response deadline has not passed.

**Editable:** All fields of the response can be changed: guests can be added and removed, the attendance of each
guest can be changed and the answers and the e-mail address can be changed. A response cannot be deleted via the
edit link.

**Questions:** The form shows the currently active questions. Existing answers are prefilled. Answers to questions
that have been deactivated since are shown read-only and remain unchanged.

**Validation:** The same validation as for submitting a response applies →
[WW-RSVP-005](#ww-rsvp-005-submitting-a-response).

**After a Change:** The host is notified about every change of a response according to the notification
settings → [WW-NOTIFY-003](notifications.md#ww-notify-003-events-and-frequency). If the response has an
e-mail address, a new confirmation e-mail with the same content as the first confirmation (summary of the response
and edit link) is sent to it → [WW-RSVP-005](#ww-rsvp-005-submitting-a-response).

**After the Deadline:** When the response deadline has passed or the event of the response is no longer the current
event, the edit link shows the response read-only, together with a notice that changes can only be made by
contacting the hosts via their contact form → [WW-CONTACT-004](contact.md#ww-contact-004-contact-form-for-the-hosts).

---

### WW-RSVP-007: Response Deadline

_Dependencies: [WW-HOST-004](host-area.md#ww-host-004-events)_

**Deadline:** Every event has its own response deadline. The hosts can define it as a date →
[WW-SET-002](settings.md#ww-set-002-host-settings). If no response deadline is defined, the date of the event is the
response deadline → [WW-HOST-004](host-area.md#ww-host-004-events).

**Validity:** The response deadline must not be after the date of the event. If the date of the event is changed to
a day before the response deadline, the response deadline is moved to the date of the event →
[WW-HOST-004](host-area.md#ww-host-004-events). Responses can be submitted and edited
until the end of the deadline day in the time zone of the event.

**After the Deadline:** The RSVP form is no longer shown. Instead, users see a notice that the deadline has passed
and that changes can only be made by contacting the hosts via their contact form →
[WW-CONTACT-004](contact.md#ww-contact-004-contact-form-for-the-hosts).

**Submission After the Deadline:** If a response is submitted or changed after the deadline, e.g. because the form was
opened before, it is rejected with the same notice. The input in the form is kept.

---

### WW-RSVP-008: Spam Protection

As the RSVP form is public, it is protected against automated submissions:

- The form contains a field that is invisible to users. A submission that fills this field is rejected, but the
  sender sees the usual confirmation, so that automated senders do not notice the rejection.
- The number of submissions from the same origin within a period of time is limited. Submissions beyond the limit
  are rejected with a notice to try again later. The limit and the period of time are configured by the operator →
  [WW-SET-001](settings.md#ww-set-001-operator-settings).

---

### WW-RSVP-009: Managing Questions

_Dependencies: [WW-RSVP-002](#ww-rsvp-002-configurable-questions), [WW-RSVP-004](#ww-rsvp-004-dependent-questions)_

The hosts can create, change, reorder, activate and deactivate the questions of the current event in the host area.
Questions of past events cannot be changed.

**Deletion:** A question without answers can be deleted. A question with answers cannot be deleted, it can only be
deactivated, so that existing answers remain readable. A question that is the condition of another question can
only be deleted or deactivated after the condition has been removed from the dependent question.

**Changes:** A question without answers can be changed completely. Of a question with answers, only the texts of the
question and of its options (e.g. to correct a typo), its order and whether it is active can be changed. To change
anything else, the question is deactivated and a new question is created, so that existing answers and the statistics
keep their meaning. Changed texts only affect answers given afterwards →
[WW-RSVP-005](#ww-rsvp-005-submitting-a-response) (Question Texts).

---

### WW-RSVP-010: Reviewing Responses

_Dependencies: [WW-RSVP-005](#ww-rsvp-005-submitting-a-response)_

The hosts can review all responses in the host area.

**Events:** Responses are shown per event. The overview, the statistics and the export can be filtered by event,
with the current event selected by default. Responses of past events can only be viewed and deleted, not
changed, so that the hosts can handle deletion requests and delete data after the retention period →
[WW-CONTACT-004](contact.md#ww-contact-004-contact-form-for-the-hosts),
[WW-LEGAL-003](legal.md#ww-legal-003-privacy-information-of-the-hosts).

**Overview:** All responses are listed with the date of submission, the date of the last change, the name of the
first guest and the attendance of all guests as symbols. Each response can be opened to see all guests and answers.

> **Example:** A response of three guests, of whom two attend, is shown with the name of the first guest and two
> green and one red symbol.

**Edit Link:** The host can retrieve the edit link of every response, e.g. to send it to a user who has
lost it or did not provide an e-mail address. The host can also regenerate the edit link, e.g. if it was passed on.
The previous edit link becomes invalid immediately.

**Deletion:** The host can delete a response, e.g. if a response was submitted twice.

**Export:** The responses of an event can be exported as a CSV file or as a print view, which the browser prints or
saves as a PDF file. Before the export, the hosts select what it contains, so that every recipient only gets the data
they need:

- which questions are included,
- whether the names of the guests and the e-mail address are included,
- whether only attending guests or all guests are included.

Guests of the same response are grouped, so that it is visible who comes with whom. The selection points out that
answers to text questions can reveal who gave them, even without names.

> **Example:** For their own overview, the hosts export all questions with names. For the caterer, they export only
> the menu choice and the allergies of attending guests, without names.

---

### WW-RSVP-011: Response Statistics

_Dependencies: [WW-RSVP-002](#ww-rsvp-002-configurable-questions),
[WW-RSVP-010](#ww-rsvp-010-reviewing-responses)_

The host area shows statistics of the responses of one event, separated into attending guests and guests not
attending:

- the number of responses,
- the number of attending guests and of guests not attending,
- for each question of the types yes/no, single choice and multiple choice, how often each answer was given,
- for each question of the type number, the sum of all answers,
- for each question of the type text, the list of all answers.

Answers to questions with the scope per guest are counted per guest, answers to questions with the scope per
response are counted per response.

**Export:** The statistics can be exported as a CSV file or as a print view, like the responses →
[WW-RSVP-010](#ww-rsvp-010-reviewing-responses). Before the export, the hosts select which questions are included and
whether only attending guests are counted. The export contains no names.

> **Example:** Two responses with 2 and 3 attending guests and one response with 1 guest not attending result in
> 5 attending guests and 1 guest not attending. If all attending guests answered the per-guest question "Which
> menu do you choose?", its answers add up to 5.
