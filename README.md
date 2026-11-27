# TyreScan

**Smarter Tyre Inspections. Better Decisions.**

TyreScan is an AI-assisted tyre inspection and management platform designed for individual vehicle owners and professional automotive businesses.

Our vision is to bring modern tyre inspection technology into one application, combining accessible consumer tools with structured professional inspection workflows.

## Product Vision

TyreScan will provide two experiences within one application:

- **Consumer Mode:** Manage personal vehicles, record tyre condition and track inspection history.
- **Professional Mode:** Manage customers, vehicles, tyre inspections and professional records.

## Launch Market

South Africa is TyreScan's initial launch market. Regulatory requirements, vehicle classes and applicable tyre standards must be researched and verified before they are used in product decisions. International expansion is a later consideration.

## Design Direction

Our visual identity is a modern, dark automotive dashboard featuring:

- Dark charcoal interfaces.
- Clean typography.
- Orange accent colours.
- Clear tyre-condition indicators.
- Simple, modern navigation.

## Platform Strategy

Android is the initial development platform. iPhone expansion is a long-term product direction, to be evaluated after the Android platform has been established. No iPhone development has been authorised or scheduled.

- One application with Professional and Consumer modes.

## Development Status

**Status: Early development. Phase 2 (Android Application Foundation) is in progress. Version 0.1.0 has been built and run on an emulator and is not released.**

The initial project documentation is in place. Version 0.1.0 of the Android application (welcome screen, Consumer and Professional mode selection, and a placeholder dashboard for each mode) has been built in Android Studio and run on an Android emulator (Medium Phone API 37.0). The project owner manually confirmed that the app launches, the welcome screen appears, mode selection works, and both placeholder dashboards open. The dashboards are placeholders only; no inspection features exist.

The five automated unit tests (`AppModeTest`) have not been confirmed as run. Result: `[TO BE CONFIRMED]`.

Version 0.1.0 has not been released. Phase 2 is not complete: the camera integration foundation and the local database foundation have not been started.

No other application features have been authorised for implementation or implemented.

## Core Planned Features

- Vehicle profiles.
- Tyre identification.
- Sidewall OCR.
- Tread-depth records.
- Visual damage observations.
- Inspection history.
- Professional inspection reports.
- Consumer and business workflows.

## Safety First

TyreScan will distinguish between four measurement categories:

- User-entered.
- Validated measurement.
- Experimental estimate.
- Unavailable.

A user-entered reading is not automatically a validated measurement.

AI-assisted observations will never independently certify a tyre as safe or roadworthy.

## Project Documentation

| File | Purpose |
|---|---|
| PRODUCT_STRATEGY.md | Official product direction |
| ROADMAP.md | Development phases |
| BACKLOG.md | Future ideas |
| CHANGELOG.md | Version history |
| CLAUDE_RULES.md | Development rules |
| DEVELOPMENT_JOURNEY.md | Chronological milestones and approved decisions |
| PUBLIC_REPOSITORY_GUIDELINES.md | Public repository safety and publishing rules |
| research/README.md | Research documentation |
| experiments/README.md | Practical experiment documentation |
| docs/README.md | Supporting documentation |
| app/README.md | Android application folder, with build and run instructions |

## Related Research Project

TyreScan TreadLab is maintained separately for research and testing.

## Project Philosophy

Build carefully. Test properly. Prioritise safety. Improve one version at a time.
