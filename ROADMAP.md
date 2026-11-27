# TyreScan - Development Roadmap

This roadmap describes the intended development direction. It does not automatically authorise implementation.

Only explicitly approved versions may be developed.

The intended MVP combines Phase 2 (Android Application Foundation) and Phase 3 (Core Inspection MVP). This describes intended product scope only. It does not authorise implementation of individual features.

## Phase 1 - Research and Preparation

Goal: Establish technical feasibility and prepare the application architecture.

Planned work:
- Review TreadLab research findings.
- Investigate Android device compatibility.
- Test camera capabilities and image quality.
- Investigate sidewall OCR.
- Research phone-only tread-depth measurement.
- Compare experimental measurements against a professional gauge.
- Research South African tyre regulations and minimum tread-depth requirements (B-029).
- Research South African vehicle classes and applicable tyre requirements (B-030).
- Research country-specific regulatory configuration to support future international expansion (B-031).
- Decide on the initial application architecture.
- Confirm the development environment.

Tread-depth research and professional gauge comparison are research and validation activities. They do not implement or approve any measurement feature in the application.

The South African regulatory items are research tasks, not confirmed legal findings or implementation approvals.

Completion criteria:
- Research findings documented.
- Technical risks identified.
- Initial architecture proposed.
- Important technical decisions reviewed.

## Phase 2 - Android Application Foundation

Goal: Create the first working Android application.

Planned work:
- Kotlin and Jetpack Compose foundation.
- Modern dark automotive design system.
- Application navigation.
- Consumer and Professional mode selection.
- Initial dashboard screens.
- Camera integration foundation.
- Local database foundation.

Completion criteria:
- Application launches successfully.
- Navigation works.
- Both modes can be accessed.
- Initial visual design is consistent.

## Phase 3 - Core Inspection MVP

Goal: Allow users to record structured tyre inspections.

Planned work:
- Basic vehicle profiles.
- Four tyre positions per vehicle.
- Tyre information records.
- Sidewall photo capture.
- OCR-assisted tyre identification.
- Manual tread-depth entry.
- Visual damage observations.
- Inspection records.
- Basic inspection history.

Completion criteria:
- A vehicle can be created.
- Tyre information can be recorded.
- An inspection can be completed and saved.
- Previous inspections can be viewed.

## Phase 4 - Measurement and Intelligence

Goal: Improve inspection assistance and implement an approved tread-depth measurement approach.

Implementation of a tread-depth measurement approach requires that the relevant Phase 1 research and validation work has been completed and that the project owner has explicitly approved implementation. Phone-only tread-depth measurement has not been validated.

Planned work:
- Application implementation of an approved tread-depth measurement approach.
- Measurement confidence and uncertainty.
- Wear-pattern analysis.
- Visual damage assistance.
- AI-assisted inspection insights.

Completion criteria:
- Any implemented measurement approach has completed the required evaluation and validation process. Its limitations are documented, and it is presented using the correct measurement category.
- No measurement is presented as a validated measurement until the required validation has been completed and approved. Unvalidated methods are presented only as experimental estimates.

## Phase 5 - Professional and Consumer Expansion

Goal: Develop complete workflows for both customer groups.

Professional:
- Customer management.
- Inspector profiles.
- Professional inspection reports.
- Business dashboards.
- Workshop workflows.

Consumer:
- Advanced personal vehicle garage and multiple-vehicle management.
- Enhanced inspection history, trends, comparisons and advanced reporting.
- Maintenance reminders.
- Tyre condition tracking.

Completion criteria:
- Both modes have useful, distinct workflows.
- Shared information is handled consistently.
- Permissions and data access are reviewed.

## Phase 6 - Business and Fleet Platform

Goal: Expand into larger business environments.

Planned work:
- Fleet management.
- Business accounts.
- Multiple locations.
- Team management.
- Reporting and analytics.
- Subscription research.
- Cloud synchronisation.
- Security and access controls.

Completion criteria:
- Business workflows are tested.
- Security and privacy requirements are reviewed.
- Business functionality is validated.

## Phase 7 - iPhone Expansion

Android is the initial development platform. iPhone expansion is a long-term product direction, to be evaluated after the Android platform has been established. No iPhone development has been authorised or scheduled.

Goal: Investigate and develop an iPhone version.

Planned work:
- Review cross-platform architecture requirements.
- Evaluate iOS camera and measurement capabilities.
- Plan iOS interface adaptation.
- Develop and test an iPhone application.

Completion criteria:
- iOS functionality is independently tested.
- Core inspection workflows are consistent across platforms.

## Development Rules

- A phase is a direction, not permission to build everything in it.
- Every version must have an explicitly defined scope.
- Maximum two small changes or features per version.
- Additional ideas must be recorded in BACKLOG.md.
- Testing and documentation are required.
- Ask for approval before implementation.
- Never commit or push without explicit user approval.
