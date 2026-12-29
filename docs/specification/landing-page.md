# Landing Page

The landing page is the start page of the public website. It welcomes users and shows the most important information
about the current event at a glance. Its content belongs to the event →
[WW-HOST-004](host-area.md#ww-host-004-events).

---

### WW-LAND-001: Landing Page

_Dependencies: [WW-HOST-004](host-area.md#ww-host-004-events), [WW-LAND-002](#ww-land-002-content-blocks)_

The landing page always shows the current event and is never empty.

**Header:** The header of the landing page always shows the name of the current event. It cannot be hidden.

**Content Blocks:** Below the header, the visible content blocks of the current event are shown in the order
defined by the hosts → [WW-LAND-002](#ww-land-002-content-blocks).

---

### WW-LAND-002: Content Blocks

The hosts compose the landing page of the current event from content blocks.

**Key Facts:** Every landing page contains exactly one key facts block. It is created automatically with a new event
→ [WW-HOST-004](host-area.md#ww-host-004-events) and can be moved, but not hidden or deleted. If it is the only
block, it fills the landing page below the header.

**Block Types:**

| Block Type              | Content                                                                                                                                                                                                  |
| ----------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Title Image             | An image with a heading and an optional subtitle                                                                                                                                                         |
| Key Facts               | The hosts, the date and, if defined, the time and the location of the current event, taken from the event data → [WW-HOST-004](host-area.md#ww-host-004-events)                                          |
| Text                    | Formatted text with headings, bold and italic text, lists and links                                                                                                                                      |
| Schedule                | A list of entries, each with a description and optionally a time and a location                                                                                                                          |
| Image                   | An image with an optional caption                                                                                                                                                                        |
| Countdown               | The remaining time until the event → [WW-LAND-003](#ww-land-003-countdown)                                                                                                                               |
| Location and Directions | One or more locations, each with an address, notes (e.g. on parking) and buttons to open the address as a destination in external map applications → [WW-LAND-004](#ww-land-004-location-and-directions) |

**Managing Blocks:** The hosts can create, change, reorder, show, hide and delete content blocks, except for the
restrictions of the key facts block. Hidden blocks are not shown to users.

**Images:** Images of content blocks are assets → [WW-LAND-005](#ww-land-005-images).

> **Example:** A landing page consists of a title image, the key facts, a welcome text, the schedule of the day, a
> countdown and the directions to the location.

---

### WW-LAND-003: Countdown

_Dependencies: [WW-HOST-004](host-area.md#ww-host-004-events)_

The countdown shows the remaining time until the date and, if defined, the time of the current event, in the time
zone of the event. If no time is defined, it counts down to the beginning of the day.

**Remaining Time:** The remaining time is the same for all users, regardless of the time zone of their device. It is
calculated with the time of the server, so that a wrong clock of the device does not distort the countdown.

- On the day of the event in the time zone of the event, the countdown shows a notice that the day has come instead
  of the remaining time.
- After the day of the event in the time zone of the event, the countdown is hidden automatically.

---

### WW-LAND-004: Location and Directions

The block shows any number of locations of the event, e.g. the registry office, the reception and the garden party.

**Locations:** Every location has a label, an address, an optional time and optional notes, and buttons that open the
address as a destination for route planning in Google Maps and in Apple Maps. The buttons are external links →
[General Principles](general-principles.md#principles) (External Links). The address is only passed to the map
application when the user selects a button.

**Carousel:** The locations are shown one at a time in a carousel that works the same way on all devices:

- The user changes the location by swiping, with buttons for the previous and the next location, and with dots below
  the block that show the position of the location. Every dot names the location it leads to, e.g. "Location 2 of 3:
  Reception".
- The carousel changes to the next location automatically about every 7 seconds, so that users notice that there are
  further locations. A button pauses and resumes the automatic change.
- The automatic change pauses while the pointer is over the block or an element of the block has the focus. It stops
  after the user changed the location for the first time, and it is off if the device asks for reduced motion.
- Locations that change automatically are not announced by screen readers.
- The next location is partly visible at the edge of the block.
- If the block has only one location, it is shown without buttons, dots and automatic change.

Maps of third parties are never embedded in the website, as loading them would transfer data of users (e.g. the IP
address) to third parties when the page is loaded.

---

### WW-LAND-005: Images

Images of content blocks are uploaded by the hosts in the host area. They are assets and not media, so they are not
part of upload links, galleries or the malware scan of media.

- The formats JPEG and PNG are supported.
- Images do not count towards the storage space for media → [WW-MEDIA-011](media.md#ww-media-011-storage).
- Every image requires an alternative text, which describes the image for users of screen readers.

---

### WW-LAND-006: Editing and Preview

_Dependencies: [WW-LAND-002](#ww-land-002-content-blocks)_

**Editing:** The hosts edit the landing page of the current event in the host area. Changes are not visible to users
until the hosts save them.

**Preview:** While editing, a preview shows the landing page as users will see it after saving. Hidden blocks are
shown in the preview, marked as hidden.

The landing pages of past events can be viewed in the host area, but not changed.
