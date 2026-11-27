# TyreScan - Changelog

All notable project changes will be recorded here.

Application development has started. Version 0.1.0 has been built and manually tested on an emulator, but it has not been released, so it remains under [Unreleased].

## [Unreleased]

### Planning
- Established the official product vision.
- Defined Consumer and Professional modes.
- Selected Android as the initial platform.
- Selected the modern dark automotive design direction.
- Established the development roadmap.
- Created the initial product backlog.
- Established Claude development and approval rules.
- Created the initial project documentation structure.

### In Progress: Version 0.1.0 (built and manually tested on an emulator; not released)
- Kotlin and Jetpack Compose Android project with the dark automotive theme and a welcome screen.
- Consumer and Professional mode selection, with a placeholder dashboard for each mode.

**Testing information (Version 0.1.0):**
- Build and manual emulator test: **2026-11-28**. Opened and built in Android Studio and run on the emulator Medium Phone API 37.0. The extracted project had not been manually modified.
- Manual checks confirmed by the project owner: the app launches; the welcome screen appears; Consumer and Professional mode selection works; Consumer Mode opens a placeholder dashboard; Professional Mode opens a placeholder dashboard.
- Not confirmed: behaviour of the "Change mode" button and the system Back button. `[TO BE CONFIRMED]`
- Automated unit tests (`AppModeTest`, 5 tests): not confirmed as run. `[TO BE CONFIRMED]`
- Physical device: not tested.

**Known limitations:** both dashboards are placeholders; the package name `com.tyrescan.app` is a placeholder; Gradle wrapper scripts (`gradlew`) are not included.

### Not Yet Implemented
- Camera integration.
- Vehicle management.
- Tyre inspection workflows.
- Sidewall OCR.
- Tread-depth recording.
- Inspection history.
- Local database.

## Version History

No application versions have been released yet.

## Changelog Rules

- Record completed changes only.
- Never mark proposed features as completed.
- Include relevant testing information.
- Keep version entries clear and chronological.
