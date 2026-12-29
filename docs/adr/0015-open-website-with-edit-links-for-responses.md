---
status: superseded by ADR-0026
date: 2026-12-02
decision-makers: MoritzRohleder
---

# Open website without guest accounts, with edit links for responses

## Changes Compared to ADR-0007

- **Responses can be edited:** Every response gets an edit link, which allows editing it until the response
  deadline. In ADR-0007, a submitted response could not be changed, because guests are not identified. As plans of
  guests change, guests should be able to update their response themselves instead of submitting a new one.
- **Optional e-mail address:** The edit link is sent to an optional e-mail address of the response and can also be
  retrieved by the host, so that no account is needed to receive it.
- All other parts of ADR-0007 (open website, no guest accounts, login only for the host, secret links for
  media) remain unchanged.

## Context and Problem Statement

About 50 guests use the website to read information, respond to the invitation and upload photos and videos. Many
guests are not experienced with technology. The host maintains the content in a protected host
area. A guest list is not to be maintained on the website.

[ADR-0007](0007-open-website-without-guest-accounts.md) decided for an open website without guest accounts, with the
consequence that guests cannot change a submitted response. However, plans of guests change, e.g. a person falls ill
after accepting the invitation, and guests should be able to update their response themselves until the response
deadline.

How do guests access the website, how can they change their response, and how is the host area protected?

## Decision Drivers

- Guests should be able to use the website without any barrier.
- Guests should be able to change their response until the response deadline.
- No guest list should have to be maintained on the website.
- As little personal data as possible should be stored.
- The host area must be protected reliably.

## Considered Options

- Open website without the possibility to change responses (as in ADR-0007)
- Open website with an edit link per response, sent by e-mail
- Personal invitation codes per household
- Accounts for guests

## Decision Outcome

Chosen option: "Open website with an edit link per response, sent by e-mail", because it keeps the website free of
barriers and guest lists, while guests can change their response without an account.

- All public pages can be used without login.
- Every response is assigned an edit link that refers uniquely to this response and allows editing it until the
  response deadline.
- Providing an e-mail address is optional. If it is provided, the guest receives the edit link with the confirmation
  e-mail. The host can retrieve the edit link of every response in the host area.
- The host area is not linked on the website and is protected by a login. Its URL is not considered a
  security measure.
- Uploading and viewing media is possible via separate secret links (e.g. as QR code) that the host can
  regenerate and deactivate.

### Consequences

- Good, because guests can use the website without registration or code.
- Good, because guests can change their response until the deadline without contacting the couple.
- Good, because no guest list has to be maintained.
- Bad, because anyone who knows the URL can submit a response, so spam protection is required.
- Bad, because anyone who knows the edit link of a response can change it, so edit links must not be guessable.
- Bad, because guests without an e-mail address can only edit their response via a link received from the
  host.
- Bad, because e-mails have to be sent to guests, which requires storing their e-mail address if provided.
- Bad, because it is not visible which guests have not responded yet.
- Bad, because wish list items cannot be reserved by a specific guest (see
  [ADR-0009](0009-wish-list-without-reservations.md)).

### Confirmation

Only the endpoints under `/api/host` require a login. Tests verify that an edit link only allows access to its own
response, that the response can only be changed until the response deadline and that it is shown read-only
afterwards.

## Pros and Cons of the Options

### Open website without the possibility to change responses

- Good, because it is the simplest solution and stores no e-mail addresses.
- Bad, because guests have to submit a new response and the host has to delete the old one, which leads to
  duplicates and additional effort.

### Open website with an edit link per response, sent by e-mail

- Good, because guests can change their response without an account.
- Good, because providing an e-mail address remains optional.
- Bad, because the edit link has to be kept secret and must not be guessable.

### Personal invitation codes per household

- Good, because responses can be changed and it is visible who has not responded yet.
- Bad, because a guest list with households has to be maintained on the website.
- Bad, because codes have to be printed on the invitations and can be lost.

### Accounts for guests

- Good, because responses can be assigned to a guest and changed later.
- Bad, because guests have to register, which is a high barrier.
- Bad, because the most personal data is stored.

## More Information

- Once this record is accepted, it supersedes [ADR-0007](0007-open-website-without-guest-accounts.md).
- The behavior of the RSVP is specified in the [functional specification](../specification/rsvp.md).
