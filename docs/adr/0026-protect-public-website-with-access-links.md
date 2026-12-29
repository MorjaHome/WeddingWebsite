---
status: accepted
date: 2026-12-29
decision-makers: MoritzRohleder
---

# Protect the public website with access links

## Changes Compared to ADR-0015

- **Access links:** The public website can only be used via an access link with a random token, e.g. printed as a QR
  code on the invitation. In ADR-0015, all public pages could be used by anyone who knows the address. The website
  contains information about the wedding (date, locations, schedule) that should not be available to people who only
  come across its address.
- **Search engines:** Every page asks search engines not to index it, and the website excludes all crawlers.
- **Turning off:** The access protection is on by default and can be turned off by the hosts. While it is off, the
  website behaves as described in ADR-0015.
- All other parts of ADR-0015 (no guest accounts, edit links for responses, login only for the host, secret links for
  media) remain unchanged.

## Context and Problem Statement

About 50 guests use the website to read information, respond to the invitation and upload photos and videos. Many
guests are not experienced with technology. The host maintains the content in a protected host area. A guest list is
not to be maintained on the website.

[ADR-0015](0015-open-website-with-edit-links-for-responses.md) decided for an open website without guest accounts.
Anyone who knows or finds the address can read the information about the wedding and submit responses, and search
engines may list the website.

How can the public website be kept from strangers and search engines without creating a barrier for the guests?

## Decision Drivers

- Guests should be able to use the website without any barrier, also on a smartphone and without typing.
- No guest list should have to be maintained on the website, and users are still not identified.
- The website should not be found via search engines or by guessing its address.
- The hosts should be able to withdraw access, e.g. if a link was passed on.
- It should be possible to show different content to different groups of guests later, e.g. the civil ceremony only
  to the guests invited to it.

## Considered Options

- Open website as in ADR-0015, excluded from search engines only
- Shared password, sent with the invitation
- Access code that is entered once and remembered in a cookie, also included in the QR code
- Access links with the token in the path, printed as QR codes

## Decision Outcome

Chosen option: "Access links with the token in the path, printed as QR codes", because the guests only have to scan
the QR code of their invitation, no entry has to be stored in the browser, and several access links make different
content for groups of guests possible later.

- All pages of the public website are reached below `/invite/<token>/`, and every link of the website keeps the token.
  The frontend sends the token with every request to the API, and the backend checks it for all public endpoints.
- The legal texts, the contact page of the developers, the `security.txt` and the link pages of edit, upload and
  gallery links can be used without an access link.
- The hosts create, deactivate and renew access links in the host area. A deactivated or renewed access link is
  invalid immediately.
- Tokens are generated with `SecureRandom` and have at least 128 bits. Requests with invalid tokens are rate limited.
- Every page sends `noindex`, the `robots.txt` excludes all crawlers, and the `Referrer-Policy` prevents that the
  address with the token is passed to other websites.

### Consequences

- Good, because guests open the website by scanning the QR code, without typing a password.
- Good, because no cookie is needed, so the storage notice does not change.
- Good, because deactivating an access link withdraws the access immediately, also for guests who opened the website
  before.
- Good, because several access links are the basis for content per group of guests.
- Bad, because the token is part of every address, so it can end up in the browser history, in bookmarks and in
  messages when guests share a link. This is accepted, as the same access link is given to many guests anyway.
- Bad, because the reverse proxy and the logs must not store the addresses, as they contain the token.
- Bad, because renewing a token makes printed QR codes useless, so it is only meant for emergencies.
- Bad, because guests who lost their invitation have to ask the hosts for the link.

### Confirmation

The security configuration and its tests confirm that all public endpoints require a valid access link while the
access protection is on, except for the endpoints listed in the specification →
[WW-PAGE-006](../specification/page-structure.md#ww-page-006-access-links).

## Pros and Cons of the Options

### Open website as in ADR-0015, excluded from search engines only

- Good, because it is the simplest solution and has no barrier.
- Bad, because anyone who knows or guesses the address can read the information about the wedding.

### Shared password, sent with the invitation

- Good, because it also works when the address is typed.
- Bad, because typing a password is a barrier for guests who are not experienced with technology.
- Bad, because the browser has to remember the login, which requires a cookie.
- Bad, because a short password that is easy to type can be guessed more easily than a random token.

### Access code that is entered once and remembered in a cookie, also included in the QR code

- Good, because it works with the QR code and when the address is typed.
- Bad, because a cookie is needed and has to be listed in the storage notice.
- Bad, because a browser that was admitted once keeps the access until the cookie expires, even if the code is
  changed.

### Access links with the token in the path, printed as QR codes

- Good, because guests only have to scan the QR code and no cookie is needed.
- Good, because access can be withdrawn immediately and several links allow content per group of guests later.
- Bad, because the token is part of every address and has to be kept out of logs and links to other websites.

## More Information

- This record supersedes [ADR-0015](0015-open-website-with-edit-links-for-responses.md).
- The behavior is specified in [WW-PAGE-006](../specification/page-structure.md#ww-page-006-access-links) and in the
  general principles (Search Engines).
- Content per group of guests is listed in the extension potential of the
  [general principles](../specification/general-principles.md#extension-potential).
