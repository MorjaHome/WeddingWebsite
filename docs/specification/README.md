# Functional Specification

This specification defines **what** the WeddingWebsite does and **how it behaves from a functional point of view**.
It describes the intended target state of the application, not a current implementation.

> [!NOTE]
> No issues have been created for the requirements yet, so the whole specification currently has the status
> planned. This note is removed when the issues are created.

How code is written in this project is defined in the [code conventions](../conventions/code-conventions.md). Why the
architecture looks the way it does is documented in the [architecture decision records](../adr/README.md).

## Structure

| File                                        | Content                                                                                         | Requirement IDs  |
| ------------------------------------------- | ----------------------------------------------------------------------------------------------- | ---------------- |
| [Glossary](glossary.md)                     | Definitions of the terms used in this specification                                             | –                |
| [General Principles](general-principles.md) | Rules that apply to the whole application, reference flows, open points and extension potential | –                |
| [RSVP](rsvp.md)                             | Responding to the invitation and managing the questions and responses                           | `WW-RSVP-NNN`    |
| [Notifications](notifications.md)           | Notifying the hosts about events via e-mail and Discord                                         | `WW-NOTIFY-NNN`  |
| [Landing Page](landing-page.md)             | Start page of the public website with its header and content blocks                             | `WW-LAND-NNN`    |
| [Wish List](wishlist.md)                    | Gift ideas for inspiration                                                                      | `WW-WISH-NNN`    |
| [FAQ](faq.md)                               | Frequently asked questions                                                                      | `WW-FAQ-NNN`     |
| [Contact](contact.md)                       | Contact to the developers and to the hosts, and `security.txt`                                  | `WW-CONTACT-NNN` |
| [Legal](legal.md)                           | Legal notice, privacy policy, storage notice and accessibility statement                        | `WW-LEGAL-NNN`   |
| [Page Structure](page-structure.md)         | Layout, menu, link pages, contact overview, error pages and access links                        | `WW-PAGE-NNN`    |
| [Host Area](host-area.md)                   | Access, events, structure and dashboard of the host area                                        | `WW-HOST-NNN`    |
| [Media](media.md)                           | Uploading, scanning, releasing and managing photos and videos                                   | `WW-MEDIA-NNN`   |
| [Settings](settings.md)                     | All settings of the operator and the hosts with their default and allowed values                | `WW-SET-NNN`     |

## Reading the Specification

- All content in blockquotes (examples, notes and reference flows) is illustrative and serves as a reading aid. All
  other content is normative. If illustrative content differs from normative content, the normative content takes
  precedence.
- Every requirement has a unique ID in the format `WW-<AREA>-<NNN>`, e.g. `WW-RSVP-001`.
- A requirement may list other requirements it depends on under **Dependencies**.
- Reference flows illustrate complete processes across several requirements. They are described in the
  [general principles](general-principles.md#reference-flows).

## Changing the Specification

- The specification is changed via pull requests and can be changed at any time, also in advance for planned
  changes. Changes of the specification do not require a changelog entry.
- When a requirement is added or changed, it is marked with the status line `Status: Planned (#<issue>)`, linking
  the issue that implements it. The issue references the requirement. The status line is removed by the pull request
  that implements the requirement.
- The specification is released in its current state, so a release may contain requirements marked as planned.
- As long as a requirement is not referenced (e.g. by an issue), it can be changed, deleted or renumbered freely.
- Once a requirement is referenced, it is not deleted when it is no longer valid, but marked as removed with the
  reason, and its ID is not reused. If the topic of a referenced requirement changes fundamentally, it should be
  marked as removed and a new requirement with a new ID should be created, so that existing references keep their
  meaning.
- Open points have to be resolved before the affected requirements are implemented. Extension potential lists ideas
  that may be specified later.
- Acceptance criteria are not part of the specification. They are defined in the issues that implement the
  requirements and reference the requirement IDs.
- Decisions with significant alternatives are documented additionally as an
  [architecture decision record](../adr/README.md).
