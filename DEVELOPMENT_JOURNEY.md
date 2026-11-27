# TyreScan — Development Journey

> **Document status: Approved reconstructed replacement — not the original recovered file.**
>
> This document has been reconstructed from project information and decisions preserved in previous conversations. It is not the original recovered file. Unknown or unconfirmed information must not be treated as fact.

## 1. Purpose

This document records the development journey of TyreScan.

It is intended to provide a chronological record of the project's progress, including:

- Project milestones and important decisions.
- Research activities and findings.
- Technical experiments and their outcomes.
- Changes in product direction.
- Challenges, mistakes and lessons learned.
- Approved development work and completed features.

The document must reflect what actually happened. It must not invent progress, exaggerate achievements or present plans as completed work.

## 2. How this document is maintained

- Entries are recorded chronologically, oldest first.
- Only confirmed information is recorded as fact.
- Research findings, assumptions, proposals and experimental results must be clearly distinguished.
- Proposed ideas must not be described as approved decisions.
- Planning must not be described as application development.
- Features must not be described as implemented unless they have been approved, built and tested.
- Unknown information must be marked `[TO BE CONFIRMED]`.
- Significant changes must be reviewed by the project owner before being treated as approved project history.

## 3. Project background and direction

TyreScan is an AI-assisted tyre inspection and management platform.

The long-term product direction is to support two user groups through one application:

- **Consumer mode:** for individual vehicle owners.
- **Professional mode:** for automotive workshops and larger inspection businesses.

South Africa is the initial launch market.

Android is the initial development platform. iPhone expansion is a long-term product direction, to be evaluated after the Android platform has been established. No iPhone development has been authorised or scheduled.

The intended product must prioritise accuracy, safety, usability and trust.

## 4. Product and development principles

The following principles guide the project:

- Never claim that an experimental phone-based measurement is accurate without supporting validation.
- Keep user-entered measurements separate from experimental estimates.
- Use a professional tread-depth gauge as a comparison reference where appropriate.
- Clearly communicate uncertainty and measurement limitations.
- Do not allow AI-generated observations to independently certify a tyre as safe or roadworthy.
- Research and verify applicable South African regulations before using them in product decisions.
- Do not treat proposed technologies as approved architecture.
- Keep TyreScan and TyreScan TreadLab as separate projects.

### Measurement terminology

TyreScan uses four measurement categories:

1. **User-entered:** a reading manually entered by the user, such as a professional gauge reading.
2. **Validated measurement:** a measurement method tested against an appropriate reference instrument and demonstrated to meet defined accuracy criteria.
3. **Experimental estimate:** an unvalidated estimate produced by a camera, algorithm or experimental method.
4. **Unavailable:** no usable measurement is available.

A user-entered measurement is not automatically a validated measurement.

## 5. Project structure and related repositories

TyreScan is maintained as the main application project.

Main repository:

https://github.com/Keanenffr-04/TyreScan

TyreScan TreadLab exists as a separate research project.

TreadLab repository:

https://github.com/Keanenffr-04/TyreScan-TreadLab

TreadLab research must not be presented as completed TyreScan application development. Any findings proposed for use in TyreScan must be reviewed for accuracy and relevance and explicitly approved by the project owner.

## 6. Research and technical direction

Research has considered potential technologies and approaches, including:

- Kotlin and Jetpack Compose.
- Android CameraX.
- Google ML Kit.
- OpenCV.
- ARCore, where device compatibility permits.
- Room for local data storage.
- Firebase or Supabase for possible backend services.
- PDF report generation.

These are proposed technologies, not confirmed final architecture decisions.

Research into phone-based tread-depth measurement, tyre damage detection and AI-assisted analysis must not be represented as validated functionality.

### Research status

The project has three distinct research items:

**Initial TyreScan Technical Research & Feasibility Report**
- Produced and reviewed.
- Gaps remain.
- Not formally approved or accepted as complete.

**Phase 1B research report**
- Prepared separately.
- Awaiting project owner review.
- Findings must not be treated as approved until reviewed.

**TyreScan TreadLab research and feasibility report**
- A separate research item associated with TreadLab and backlog item B-001.
- Its completion and approval status must not be assumed.

## 7. Roadmap and product scope

TyreScan has a seven-phase roadmap:

1. Research and Preparation.
2. Android Application Foundation.
3. Core Inspection MVP.
4. Measurement and Intelligence.
5. Professional and Consumer Expansion.
6. Business and Fleet Platform.
7. iPhone Expansion.

The intended MVP combines Phase 2 and Phase 3.

This represents intended product scope only. It does not authorise implementation of individual features.

The roadmap and backlog must remain aligned. In particular:

- Tread-depth research belongs in Phase 1; application implementation belongs in Phase 4 after sufficient validation and approval.
- Basic vehicle profiles belong in Phase 3; advanced garage and vehicle-management functionality belongs in Phase 5.
- Basic inspection history belongs in Phase 3; enhanced history, trends and reporting belong in Phase 5.

Existing backlog IDs B-001 to B-028 must remain unchanged unless the project owner explicitly approves otherwise.

## 8. South African launch market

South Africa is TyreScan's initial launch market.

Regulatory requirements, vehicle classes and applicable tyre standards must be researched and verified before they are used in product decisions.

The following research items have been approved for addition to the backlog:

- B-029: South African tyre regulations and minimum tread-depth requirements.
- B-030: South African vehicle classes and applicable tyre requirements.
- B-031: Country-specific regulatory configuration to support future international expansion.

These are research tasks, not confirmed legal findings or implementation approvals.

International expansion is a later consideration.

## 9. Development and version-control rules

Project development must follow the approved version-control process.

- No implementation without explicit project owner approval.
- No commits, pushes or publication without explicit approval.
- Each software version is limited to a maximum of two small changes or features.
- Additional ideas must be recorded in BACKLOG.md for future consideration.
- Changes must be tested and reported accurately.
- Each software version should include the agreed deliverables, documentation, test results, limitations, PowerShell instructions and a suggested commit message.
- The project owner retains control over project decisions.

The preparation package version v0.0.1 is a documentation and repository-preparation version, not an application software release.

## 10. Project milestones

### Initial project documentation

The original project documentation included:

- README.md
- PRODUCT_STRATEGY.md
- ROADMAP.md
- BACKLOG.md
- CHANGELOG.md
- CLAUDE_RULES.md

These documents established the initial product direction, roadmap, backlog and working rules.

### Research and feasibility

Technical research was conducted to investigate the feasibility of the proposed tyre inspection platform.

The initial Technical Research & Feasibility Report was produced and reviewed, but remains formally unapproved as complete.

A separate Phase 1B research report was prepared and is awaiting review.

### Separate research project

TyreScan TreadLab exists as a separate research project with its own repository.

It must remain distinct from the main TyreScan application.

### Public repository preparation

The project owner approved preparation of a public repository documentation package named:

**TyreScan Public Repository Preparation v0.0.1**

This package is intended to organise and prepare project documentation and repository safety rules.

It is not an application software release.

Its contents must be reviewed and approved before final packaging or publication.

## 11. Current project status

The following distinctions must be maintained:

| Area | Current status |
|---|---|
| Product direction | Established |
| Main project documentation | Original documents available for review and updating |
| Initial technical research report | Produced and reviewed; not formally approved as complete |
| Phase 1B research report | Awaiting review |
| TreadLab research report | Status to be confirmed |
| Android application implementation | Version 0.1.0 (welcome screen, mode selection, placeholder dashboards) built and run on an emulator; manually checked by the project owner on 2026-11-28; unit test result `[TO BE CONFIRMED]`; not released. Phase 2 in progress. |
| Phone-only tread-depth validation | Not established |
| South African regulatory research | Backlog tasks approved; findings not yet confirmed |
| Public repository preparation v0.0.1 | Documentation preparation and review |

No application feature should be described as implemented based solely on the roadmap, research or planning documents.

## 12. Future entries

Future entries should use the following structure:

### [DATE] — [MILESTONE OR EVENT]

**Category:** Research / Planning / Experiment / Development / Decision

**Status:** Proposed / Ongoing / Completed / Abandoned / Inconclusive / Approved

**What happened:**

Describe the actual event or work carried out.

**Outcome:**

Record confirmed results or decisions.

**Limitations and outstanding work:**

Record anything incomplete, uncertain or requiring further validation.

**Approval:**

State whether the project owner approved the outcome, or mark `[TO BE CONFIRMED]`.

## 13. Entries

### 2026-11-27: Version 0.1.0 code written

**Category:** Development

**Status:** Completed (initial code written; emulator testing recorded separately)

**What happened:**

The project owner approved Version 0.1.0 with two changes: a Kotlin and Jetpack Compose Android project with the dark automotive theme and a welcome screen, and Consumer and Professional mode selection with a placeholder dashboard for each mode. The code was written and checked statically (file structure, resource references, bracket balance and imports). It could not be compiled or run in the environment where it was written.

**Outcome:**

Source code delivered. Build result and test result are not yet known.

**Limitations and outstanding work:**

The project has not been built or run. No automated test has been executed. The Android package name `com.tyrescan.app` is a placeholder. The Gradle wrapper scripts are not included.

**Approval:**

Scope approved by the project owner on 2026-11-27. Build verification: `[TO BE CONFIRMED]`.

### 2026-11-28: Version 0.1.0 local emulator test

**Category:** Development

**Status:** Completed (manual emulator test only)

**What happened:**

The project owner opened the Version 0.1.0 project in Android Studio and ran it on the emulator Medium Phone API 37.0. The extracted project had not been manually modified. The project owner manually confirmed that the app launches, the welcome screen appears, Consumer and Professional mode selection works, and each mode opens a placeholder dashboard.

**Outcome:**

Version 0.1.0 builds and runs on this emulator and the manual checks above passed. The dashboards are placeholders, not working inspection systems.

**Limitations and outstanding work:**

- This entry records the manual emulator test only. Other testing is not complete:
  - The five `AppModeTest` unit tests have not been confirmed as run. `[TO BE CONFIRMED]`
  - The "Change mode" button and Back button behaviour were not recorded as confirmed. `[TO BE CONFIRMED]`
- Tested on one emulator only. No physical device test is recorded.
- The emulator (API 37.0) is newer than the project's configured compile and target level (API 35). The app ran anyway, but wider compatibility is not established.
- The package name `com.tyrescan.app` is still a placeholder. Gradle wrapper scripts are still not included.
- Phase 2 is not complete: the camera integration foundation and the local database foundation have not been started.
- Version 0.1.0 has not been released.

**Approval:**

Test results reported by the project owner. Release of Version 0.1.0: not approved.

---

*This document must be updated as the project progresses. Accuracy and traceability are more important than making the project appear further advanced than it is.*
