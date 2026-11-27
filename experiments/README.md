# experiments/README.md

> **Document status: Approved reconstructed replacement — not the original recovered file.**
> This file was recreated in a later session after the original was lost along with the previous working conversation. It is not the original file, and it was written without access to the original wording. It contains no experimental results. Anything that could not be established from information supplied by the project owner is marked `[TO BE CONFIRMED]`.

## 1. Purpose

This folder is intended for TyreScan application experiments.

Experiments are practical tests used to validate areas that TyreScan's technical feasibility research has identified as needing validation. This folder holds the records of those experiments.

## 2. Current status

- **No experiments have been recorded in this folder yet.**
- Nothing in this document should be read as a completed test, a measurement or a confirmed result.
- Tests discussed elsewhere (for example in earlier conversations) must not be assumed to have been recorded here.

## 3. Areas currently requiring practical validation

The following are statements of the current position, not experiment results.

- Phone-only tread-depth estimation has not been validated as equivalent to a professional tread-depth gauge.
- A professional tread-depth gauge is available for future comparison testing.
- The HONOR 90 Lite (CRT-NX1), running Android 15 and MagicOS 9, is a possible test device. ARCore compatibility has not been established as suitable.

Whether a test on this device is planned, and when, is `[TO BE CONFIRMED]`.

## 4. Experiment status labels

Every experiment record must state clearly which status applies.

- **Proposed experiment:** an experiment that has been suggested or planned but not started. No data has been collected. It must not report results.
- **Ongoing experiment:** an experiment that has started but is not finished. Any data shown is partial and must be labelled as such. It must not report final conclusions.
- **Completed experiment:** an experiment that has been carried out in full and documented, including its results, limitations and conclusions.
- **Abandoned / inconclusive experiment:** An experiment that was stopped before completion, could not be completed, or did not produce a reliable conclusion. Its available observations, partial results where applicable, limitations and reason for stopping must still be documented. It must not be presented as a successful or completed validation.

Rules:

- Do not describe an experiment as ongoing or completed unless it actually is.
- Do not describe partial results as final.
- Where the status is not known, write `[TO BE CONFIRMED]`.

## 5. What each experiment record should contain

Where applicable, each experiment record should include:

- **Purpose:** the question the experiment is meant to answer.
- **Method:** how the experiment was carried out.
- **Equipment:** the devices, tools and reference instruments used, including the test device and software version where relevant.
- **Observations:** what was seen during the experiment.
- **Results:** the measured outcomes.
- **Limitations:** factors that limit how far the results can be trusted or generalised.
- **Conclusions:** what the project owner considers the experiment shows, and what it does not show.

Dates, conditions and any other details that are not known must be recorded as `[TO BE CONFIRMED]`, not guessed.

## 6. Separating measurements, observations, assumptions and interpretations

Each experiment record must keep these four things clearly apart, with separate headings or labels.

- **Measured results:** values actually recorded, with their units and how they were obtained.
- **Observations:** what was noticed, without drawing conclusions from it.
- **Assumptions:** things taken as true without having been verified in that experiment.
- **Interpretations:** what the results are thought to mean. These are opinions and must not be presented as measured results.

An assumption or interpretation must never be written so that it reads as a measurement.

## 7. Tread-depth experiments

- A professional tread-depth gauge reading should be used as the comparison reference where appropriate.
- Phone-based estimates and gauge readings must be recorded separately and compared, not merged.
- Phone-only estimation has not been validated as equivalent to a professional gauge. No experiment record may claim that phone-based measurement is accurate unless the recorded results actually support that claim.
- Details such as the number of tyres, the measurement positions, the gauge model, the acceptable error and the way the comparison is carried out are `[TO BE CONFIRMED]`.

## 8. Public repository safety

Sensitive or unapproved material must not be published in this folder. Experiment records may involve photographs, vehicle details and test data, so check each of these carefully before publishing.

Do not publish real customer or workshop inspection records, private inspection photographs, identifiable image metadata, or vehicle-identifying information unless the project owner has approved it for public release.

See PUBLIC_REPOSITORY_GUIDELINES.md for the complete rules.

## 9. Relationship to TyreScan TreadLab

TyreScan TreadLab is maintained in a separate GitHub repository (https://github.com/Keanenffr-04/TyreScan-TreadLab). It is not a folder inside the main TyreScan repository.

Experiments recorded in this folder are for the main TyreScan application. TreadLab material must not be mixed into this folder or into the main application. Documentation must refer to the two as distinct things.

## 10. Related documents

- README.md
- PUBLIC_REPOSITORY_GUIDELINES.md
- ROADMAP.md
- BACKLOG.md
- DEVELOPMENT_JOURNEY.md
- research/README.md
- docs/README.md
- app/README.md
