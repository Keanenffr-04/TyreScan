# PUBLIC_REPOSITORY_GUIDELINES.md

> **Document status: Approved reconstructed replacement — not the original recovered file.**
> This file was recreated in a later session after the original was lost along with the previous working conversation. It is not the original file, and it was written without access to the original wording. Anything that could not be established from information supplied by the project owner is marked `[TO BE CONFIRMED]`.

## 1. Purpose

These guidelines describe how the TyreScan public repository is organised and what standards its content must meet. They apply to everything published in the repository.

## 2. Status of this document

- Version: Approved reconstructed replacement — not the original recovered file.
- Companion documents already reviewed and approved by the project owner: README.md, PRODUCT_STRATEGY.md, ROADMAP.md, BACKLOG.md, CHANGELOG.md, CLAUDE_RULES.md, DEVELOPMENT_JOURNEY.md.
- If this document conflicts with another approved project document, stop and ask the project owner to resolve the conflict. Do not independently decide which document takes precedence.

## 3. Repository structure

| Path | Intended purpose | Notes |
|------|------------------|-------|
| `app/` | The main TyreScan application | Android application module (Version 0.1.0 placeholder foundation). The Gradle build files are in the repository root, outside `app/`. |
| `research/` | Research material | Contents `[TO BE CONFIRMED]` |
| `experiments/` | Experiments | Contents `[TO BE CONFIRMED]` |
| `docs/` | Project documentation | Contents `[TO BE CONFIRMED]` |

TyreScan TreadLab is maintained in a separate GitHub repository: https://github.com/Keanenffr-04/TyreScan-TreadLab

It is not a folder inside the main TyreScan repository.

## 4. Separation of TyreScan TreadLab

TyreScan TreadLab is kept completely separate from the main TyreScan application. It is maintained in its own GitHub repository (https://github.com/Keanenffr-04/TyreScan-TreadLab) and is not a folder inside the main TyreScan repository.

- TreadLab material must not be mixed into the main application.
- The main application must not depend on TreadLab.
- Documentation must refer to the two as distinct things and must not describe one as part of the other.
- Any further technical mechanism that enforces this separation (for example build targets or dependencies) is `[TO BE CONFIRMED]`.

## 5. Accuracy and honesty rules

All published content must be accurate and traceable to the project owner's decisions.

- Do not state or imply research findings that have not actually been obtained.
- Do not describe experiments as completed unless they have been completed and documented.
- Do not describe development milestones as reached unless they have been reached.
- Do not present technical decisions as final unless the project owner has confirmed them.
- Where information is missing, write `[TO BE CONFIRMED]` rather than guessing.
- Documents that were recreated rather than recovered must say so clearly.

## 6. Technology stack

The technology stack is **proposed and not confirmed**. No technology has been formally selected as the final application stack. Documentation must not present any technology as a final choice until the project owner confirms it.

Proposed technologies (proposals only, not confirmed decisions):

- Kotlin
- Jetpack Compose
- CameraX
- ML Kit
- OpenCV
- ARCore, if device compatibility permits
- Room
- Firebase or Supabase, with the final choice pending research and approval
- PDF report generation

Confirmed stack: none at the time of writing.

## 7. What may and may not be published

Must not be committed to the public repository:

- Credentials, API keys, passwords, tokens and secrets.
- Personal, customer or vehicle-identifying information.
- Real customer or workshop inspection records.
- Private inspection photographs and identifiable image metadata.
- Private AI conversations.
- Confidential business information.
- Unapproved datasets, images, models or third-party material.
- Anything the project owner has not approved for public release.

## 8. Review and approval

- New or changed documents are reviewed and approved by the project owner before they are added to the public repository.

## 9. Contributions, licence and contact

- Contribution policy: `[TO BE CONFIRMED]`
- Licence: `[TO BE CONFIRMED]`
- Contact or maintainer details: `[TO BE CONFIRMED]`
