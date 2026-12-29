# Media

Users upload photos and videos via upload links, which the hosts share e.g. as QR codes. Uploaded files are checked
and scanned for malware before they are processed. The hosts release the media to the guests via gallery links.

Images that the hosts upload for other functions (e.g. the landing page or the wish list) are assets of these
functions and not media in the sense of this file.

---

### WW-MEDIA-001: Upload Links

_Dependencies: [WW-NOTIFY-005](notifications.md#ww-notify-005-alert-channel)_

Users upload media via upload links. The hosts manage the upload links in the host area.

**Multiple Links:** The hosts can create any number of upload links. Each upload link has a name, e.g. "Ceremony" or
"Party". Every uploaded file is assigned to the upload link it was uploaded with.

**Events:** Every upload link is assigned to the event that was current when it was created →
[WW-HOST-004](host-area.md#ww-host-004-events). Upload links remain manageable after their event has passed: they
can still be activated, deactivated, regenerated and their files can be downloaded.

**Prerequisite:** An upload link can only be created or activated if the alert channel has at least one recipient
→ [WW-NOTIFY-005](notifications.md#ww-notify-005-alert-channel), and the required privacy information of the hosts is
filled → [WW-LEGAL-003](legal.md#ww-legal-003-privacy-information-of-the-hosts).

**Activation:** An upload link is active or inactive. Only the hosts activate and deactivate upload links. An
inactive upload link shows a notice that uploads are currently not possible. Upload links cannot be deleted, only
deactivated.

**Regeneration:** The hosts can regenerate the address of an upload link. The previous address becomes invalid
immediately. The name and the assigned files of the upload link remain unchanged.

**QR Code:** For every upload link, a QR code can be downloaded for printing as a PNG image.

---

### WW-MEDIA-002: Upload Page

_Dependencies: [WW-MEDIA-001](#ww-media-001-upload-links), [WW-MEDIA-003](#ww-media-003-supported-formats-and-limits)_

The upload page is opened via an active upload link and can be used without login.

**Information and Consent:** Before the first upload, the upload page shows a fixed information text and a
mandatory checkbox. The information text states that

- uploaded files are checked and scanned for malware,
- uploaded files are visible to everyone with a gallery link once the hosts release them,
- the uploader name, if provided, is shown in the gallery together with the files,
- the hosts can hide or delete uploaded files,
- location data is removed from uploaded files → [WW-MEDIA-007](#ww-media-007-metadata),

and links the privacy policy. With the checkbox, the user confirms to agree and to have the right to share the files.
The consent is requested for every upload process, i.e. once for all files selected and uploaded together, not per
file.

**Uploader Name:** The user can optionally enter a name, which is stored with the uploaded files and shown in the
gallery → [WW-MEDIA-009](#ww-media-009-gallery). Without a name, the files are uploaded anonymously.

**Own Uploads:** The upload page lists the files the user uploaded during the current visit, with the progress and
the state of each upload (e.g. uploading, completed, rejected). Files of other users are never shown on the upload
page. The list is not kept after the visit.

---

### WW-MEDIA-003: Supported Formats and Limits

**Formats:** The following formats are supported, as they can be used on all common operating systems:

| Kind   | Formats   |
| ------ | --------- |
| Images | JPEG, PNG |
| Videos | MP4, MOV  |

The hosts can deselect single formats → [WW-SET-002](settings.md#ww-set-002-host-settings). Files of other formats are
rejected with a message naming the allowed formats.

**Format Check:** The format of a file is determined by its content, not by its file name.

**File Size:** The hosts define the maximum size of a single file → [WW-SET-002](settings.md#ww-set-002-host-settings).
Larger files are rejected with a message stating the maximum size.

> **Note:** iPhones store photos as HEIC by default, but usually convert them to JPEG automatically when uploading
> them via a browser.

---

### WW-MEDIA-004: Resumable Upload

Uploads of large files can be interrupted, e.g. by an unstable mobile connection. An interrupted upload is resumed
where it stopped, instead of starting again, as long as the upload page is open.

---

### WW-MEDIA-005: Duplicate Files

_Dependencies: [WW-MEDIA-002](#ww-media-002-upload-page), [WW-MEDIA-006](#ww-media-006-malware-scan-and-quarantine)_

Before a file is uploaded, it is checked whether a file with identical content already exists, regardless of who
uploaded it.

**Duplicate Found:** The user sees a notice that the file already exists, together with the preview of the selected
file and the preview of the existing file side by side, so that both can be compared. The user can choose to skip
the file or to upload it anyway. The preview of the existing file is only shown if the existing file has the scan
status clean → [WW-MEDIA-006](#ww-media-006-malware-scan-and-quarantine). Information about the existing file beyond
its preview (e.g. the name of the uploader) is never shown.

---

### WW-MEDIA-006: Malware Scan and Quarantine

_Dependencies: [WW-NOTIFY-005](notifications.md#ww-notify-005-alert-channel)_

Every uploaded file is scanned for malware after the upload has been completed. The user does not wait for the scan.

**Scan Status:**

| Status      | Meaning                                                               |
| ----------- | --------------------------------------------------------------------- |
| Pending     | The file has not been scanned yet, or the scan could not be completed |
| Clean       | The scan was completed and no malware was found                       |
| Quarantined | Malware was found, or the file exceeded a limit of the scan           |

**Processing:** Only files with the status clean are processed (e.g. previews are generated), shown in galleries and
included in downloads for users. Files with the status pending are scanned again later. If a file is still pending after
a period configured by the hosts → [WW-SET-002](settings.md#ww-set-002-host-settings), the hosts are notified via the
alert channel → [WW-NOTIFY-005](notifications.md#ww-notify-005-alert-channel).

**Quarantine:** If a file is quarantined, the hosts are notified immediately via the alert channel →
[WW-NOTIFY-005](notifications.md#ww-notify-005-alert-channel). In the host area, the hosts can review a quarantined
file and

- download it, together with a warning that it may contain malware and should only be opened with care,
- delete it,
- release it, e.g. in case of a false positive. A released file is treated like a clean file.

A quarantined file is never displayed in the browser.

---

### WW-MEDIA-007: Metadata

**Stored Metadata:** Metadata of a file that is relevant for the media, e.g. the capture time, the dimensions or the
duration of a video, is stored and used e.g. for sorting.

**Location Data:** Location data is removed from every file when it is processed. Until then, it is only contained
in the unprocessed original of a pending or quarantined file, which is removed when the file has been processed or is
deleted. Location data is never delivered to users. The only exception is the download of a quarantined file by the
hosts → [WW-MEDIA-006](#ww-media-006-malware-scan-and-quarantine).

---

### WW-MEDIA-008: Gallery Links

_Dependencies: [WW-MEDIA-001](#ww-media-001-upload-links)_

Users view the released media via gallery links. The hosts manage the gallery links in the host area.

**Multiple Links:** The hosts can create any number of gallery links. Each gallery link has a name and a selection of
upload links, which may belong to different events. A gallery link shows the files of the selected upload links.
Gallery links can be created and managed regardless of the current event.

**Activation:** A new gallery link is inactive. Only the hosts activate and deactivate gallery links. An inactive
gallery link shows a notice that the gallery is not available yet. Gallery links cannot be deleted, only
deactivated.

**Regeneration:** The hosts can regenerate the address of a gallery link. The previous address becomes invalid
immediately.

**QR Code:** For every gallery link, a QR code can be downloaded for printing as a PNG image.

> **Example:** The gallery link "Family" contains the upload links "Ceremony" and "Party", while the gallery link
> "Friends" only contains "Party".

---

### WW-MEDIA-009: Gallery

_Dependencies: [WW-MEDIA-006](#ww-media-006-malware-scan-and-quarantine), [WW-MEDIA-008](#ww-media-008-gallery-links)_

The gallery is opened via an active gallery link and can be used without login. It shows all files of the selected
upload links that are clean and not hidden.

**Uploader Name:** The uploader name of a file is shown with the file, if it was provided.

**Overview:** The files are shown as previews in a grid, sorted by capture time or, if it is unknown, by upload time.
The overview is shown page by page → [General Principles](general-principles.md#principles) (Long Lists).

**Single View:** A file can be opened in full size. Videos are played in the browser. If a video cannot be played in
the browser, it is offered for download instead.

**Downloads:** Every file can be downloaded on its own. All files of the gallery can be downloaded together as one
archive, containing one folder per upload link.

---

### WW-MEDIA-010: Managing Media

_Dependencies: [WW-MEDIA-006](#ww-media-006-malware-scan-and-quarantine)_

The hosts manage all uploaded files in the host area.

**Overview:** All files are listed with their preview, event, upload link, uploader name, upload time and scan
status. The list can be filtered by event, upload link and scan status.

**Hiding:** A file can be hidden. Hidden files are not shown in any gallery and not included in downloads for users.
They can be shown again at any time.

**Uploader Name:** The hosts can remove the uploader name of one or several files, e.g. on request of the uploader.
The files themselves remain unchanged.

**Deletion:** A file can be deleted after a confirmation. Deletion is final.

**Download:** The hosts can download all files or the files of selected upload links, including hidden files, as one
archive with one folder per upload link.

---

### WW-MEDIA-011: Storage

_Dependencies: [WW-NOTIFY-005](notifications.md#ww-notify-005-alert-channel)_

**Usage:** The host area shows the storage used by media in relation to the storage space for media.

**Storage Space:** The operator defines the storage space for media →
[WW-SET-001](settings.md#ww-set-001-operator-settings). The hosts can see it, but not change it. Only media count
towards the storage space, assets do not. Uploads that would exceed the storage space or the available storage of the
server are rejected with a message that no more files can be uploaded at the moment.

**Warning:** The hosts define a threshold as a percentage of the storage space →
[WW-SET-002](settings.md#ww-set-002-host-settings). When it is reached, the hosts are notified immediately via the alert
channel. When uploads are rejected because the storage is full, the hosts are notified as well.
