# TyreScan Android Application

> **Document status: Approved reconstructed replacement — not the original recovered file.**
>
> This document has been prepared from project information and decisions preserved in previous conversations. It is not the original recovered file. Unknown or unconfirmed information is marked `[TO BE CONFIRMED]`.

## 1. Purpose

The `app/` directory is intended to contain the Android application for TyreScan.

TyreScan is an AI-assisted tyre inspection and management platform designed to support both individual vehicle owners and professional automotive businesses.

This directory is the Android application module. Version 0.1.0 has been built and run on an emulator. It provides basic navigation and placeholder dashboards only, and must not be described as a working inspection application. It has not been released.

## 2. Current application status

- Android is the initial development platform.
- Version 0.1.0 (welcome screen, Consumer and Professional mode selection, and placeholder dashboards) has been approved by the project owner. No other application feature is authorised.
- Version 0.1.0 was built and run on the emulator Medium Phone API 37.0 and manually checked by the project owner on 2026-11-28. The unit test result is `[TO BE CONFIRMED]`. Version 0.1.0 is not released, and Phase 2 is in progress.
- No final application architecture or technology stack has been approved. Version 0.1.0 uses only Kotlin and Jetpack Compose. The other proposed technologies are not used yet.
- No application features should be described as implemented unless they have been approved, built and tested.
- The Version 0.1.0 structure is described in section 8. The final source-code structure and build configuration remain `[TO BE CONFIRMED]`.

## 3. Product direction

TyreScan is intended to be one application with two modes:

- **Consumer mode:** for individual vehicle owners.
- **Professional mode:** for automotive workshops and larger inspection businesses.

The initial launch market is South Africa.

Android is the initial development platform. iPhone expansion is a long-term product direction, to be evaluated after the Android platform has been established. No iPhone development has been authorised or scheduled.

The intended interface direction is a modern, dark automotive dashboard.

## 4. Proposed technologies

The following technologies have been considered during research. None should be treated as an approved final technology decision solely because it appears in this list.

| Technology | Proposed purpose | Status |
|---|---|---|
| Kotlin | Android application development | Proposed |
| Jetpack Compose | User interface | Proposed |
| CameraX | Camera functionality | Proposed |
| Google ML Kit | OCR and text recognition | Proposed |
| OpenCV | Image processing and computer vision | Proposed |
| ARCore | Potential augmented-reality measurement support | Proposed; device compatibility requires research |
| Room | Local database | Proposed |
| Firebase or Supabase | Possible backend services | Not selected |
| PDF generation | Inspection report generation | Proposed |

The final technology stack requires research, review and explicit project owner approval.

## 5. Planned application capabilities

The product strategy describes a future inspection workflow that may include:

- Vehicle profiles.
- Four tyre positions per vehicle.
- Tyre sidewall photography.
- OCR-assisted tyre identification.
- User-entered tread-depth readings.
- Visual tyre damage observations.
- Inspection records and history.
- Consumer and Professional modes.

These are intended product capabilities, not confirmation that the features have been implemented or individually authorised for development.

Advanced AI diagnosis, phone-only tread-depth measurement, fleet management, subscriptions and iPhone development remain outside the initial MVP scope as currently planned.

## 6. Measurement accuracy and safety

TyreScan must clearly distinguish between four measurement categories:

1. **User-entered:** a reading manually entered by the user, such as a professional gauge reading.
2. **Validated measurement:** a measurement method tested against an appropriate reference instrument and demonstrated to meet defined accuracy criteria.
3. **Experimental estimate:** an unvalidated estimate produced by a camera, algorithm or experimental method.
4. **Unavailable:** no usable measurement is available.

A manually entered reading must not automatically be described as validated.

Phone-based tread-depth estimation must not be presented as equivalent to a professional tread-depth gauge unless appropriate testing demonstrates that it meets defined accuracy criteria.

AI-generated observations must not independently certify a tyre as safe or roadworthy.

Uncertainty, limitations and measurement sources must be communicated clearly.

## 7. Research and experiments

Research documents for the main TyreScan application belong in `research/`.

Practical application experiments and their records belong in `experiments/`.

The following research status distinctions must be maintained:

- The initial TyreScan Technical Research & Feasibility Report was produced and reviewed, but has not been formally approved as complete.
- The separate Phase 1B research report is awaiting project owner review.
- TyreScan TreadLab research is maintained separately.

No research finding should be treated as an approved application decision until it has been reviewed and explicitly approved.

## 8. Folder structure

Version 0.1.0 uses the standard Android Gradle layout. The Gradle project files are in the repository root and this `app/` folder is the application module:

- `settings.gradle.kts`, `build.gradle.kts`, `gradle.properties` and `gradle/wrapper/gradle-wrapper.properties` (repository root): build configuration.
- `app/build.gradle.kts`: module configuration and dependencies.
- `app/src/main/java/com/tyrescan/app/`: Kotlin source code (`MainActivity`, `navigation/`, `ui/theme/`, `ui/screens/`, `ui/components/`).
- `app/src/main/res/` and `app/src/main/AndroidManifest.xml`: resources and manifest.
- `app/src/test/`: unit tests.

The package name `com.tyrescan.app` is a placeholder. `[TO BE CONFIRMED]`

The final structure may later include:

- Application source code.
- Build and project configuration.
- User-interface resources.
- Application assets.
- Tests.
- Build and setup documentation.

These are anticipated categories only. Their exact structure and implementation remain `[TO BE CONFIRMED]`.

## 9. Relationship to other project directories

The main TyreScan repository separates application development from research, experiments and supporting documentation.

- `app/` — Android application.
- `research/` — technical and product research.
- `experiments/` — practical tests and experiment records.
- `docs/` — supporting project documentation.

The main project repository is:

https://github.com/Keanenffr-04/TyreScan

## 10. TyreScan TreadLab

TyreScan TreadLab exists as a separate research project.

Repository:

https://github.com/Keanenffr-04/TyreScan-TreadLab

It is not part of the main TyreScan application directory.

TreadLab findings must not automatically become application features or approved technical decisions.

Any TreadLab findings proposed for use in TyreScan must first be reviewed for accuracy and relevance and then explicitly approved by the project owner.

## 11. Public repository safety

Before publishing application files, check that they do not contain:

- API keys, passwords, tokens or credentials.
- Private customer or workshop information.
- Identifiable vehicle or inspection records.
- Private photographs or image metadata.
- Unapproved third-party code, assets or datasets.
- Confidential information.

The repository `.gitignore` helps exclude local and sensitive files but does not replace manual review.

Refer to `PUBLIC_REPOSITORY_GUIDELINES.md` for the complete public repository rules.

## 12. Related documents

- `README.md`
- `PRODUCT_STRATEGY.md`
- `ROADMAP.md`
- `BACKLOG.md`
- `CHANGELOG.md`
- `CLAUDE_RULES.md`
- `DEVELOPMENT_JOURNEY.md`
- `PUBLIC_REPOSITORY_GUIDELINES.md`
- `research/README.md`
- `experiments/README.md`
- `docs/README.md`

## 13. Building and running Version 0.1.0

> **Important: this version is unreleased.** It has been built and run on one emulator (Medium Phone API 37.0). The unit tests have not been confirmed as run. If anything fails on your computer, copy the red error text and send it to Claude. Do not try to fix it yourself.

### What you need

- A Windows PC with about 10 GB of free disk space and an internet connection (the first build downloads a lot).
- **Android Studio**. You do not need Visual Studio Code.
- Either your HONOR 90 Lite with a USB cable, or an emulator (a virtual phone) created inside Android Studio.

### Step 1: Install Android Studio

Open Windows PowerShell and run:

```powershell
winget install --id Google.AndroidStudio -e
```

If this does not work, download Android Studio from https://developer.android.com/studio and install it normally. Start Android Studio, choose the **Standard** setup and accept the licences.

### Step 2: Extract the project into a new folder

1. Put the project ZIP file in your Downloads folder. Its name looks like `TyreScan-v0_1_0-source.zip` (with underscores). Some downloads or tools show dots instead (`TyreScan-v0.1.0-source.zip`), and a repeated download may add a number such as `(1)`. Use the exact name you see in File Explorer.
2. Open Windows PowerShell and run the first line below. Change the file name inside the quotes if yours is different.

```powershell
$zip = "$env:USERPROFILE\Downloads\TyreScan-v0_1_0-source.zip"
```

3. Check that PowerShell can find the file:

```powershell
Test-Path $zip
```

   It should print `True`. If it prints `False`, the file name is not exactly right. Fix the name in step 2 and try again. Do not continue until you see `True`.

4. Extract the ZIP into a new folder:

```powershell
Expand-Archive -Path $zip -DestinationPath "$env:USERPROFILE\TyreScan-v0.1.0-source"
```

This creates a new folder called `TyreScan-v0.1.0-source` in your user folder and extracts the project into it. It does not overwrite anything and does not run any Git command. If PowerShell says the folder or files already exist, stop and do not force it. Choose a different folder name or ask Claude.

> **Warning:** Do not copy these files over a TyreScan project folder you are already working in. That can replace files, overwrite your own changes and damage your Git setup. If you need to update an existing project folder, make a backup copy first and ask Claude for separate, specific instructions.

### Step 3: Open the project

1. In Android Studio choose **Open**.
2. Select the folder that contains `settings.gradle.kts`. If you followed Step 2, this is the `TyreScan` folder inside `TyreScan-v0.1.0-source` in your user folder.
3. Choose **Trust Project** if asked.
4. Wait while Gradle syncs. The first time can take 5 to 15 minutes. Progress shows at the bottom of the window.
5. If Android Studio offers to install the **Android SDK Platform 35** or other missing components, accept.
6. If Android Studio offers to upgrade the Android Gradle Plugin, Gradle or Kotlin, choose not to for now and tell Claude.

### Step 4: Run the app

**On your HONOR 90 Lite:**

1. Go to Settings, then About phone, and tap **Build number** seven times to enable Developer options.
2. Go to Settings, then System & updates, then Developer options, and switch on **USB debugging**.
3. Connect the phone with a USB cable and tap **Allow** on the phone.
4. To check that the computer can see the phone, run this in PowerShell. Your phone should be listed as `device`:

```powershell
& "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" devices
```

**Or on an emulator:** open **Device Manager** in Android Studio, choose **Create Device**, pick a Pixel phone and an Android 15 (API 35) image, and start it. Version 0.1.0 was tested on the emulator **Medium Phone API 37.0**. The Pixel API 35 suggestion remains valid but was not the image used.

Then pick your device in the toolbar and press the green **Run** button.

### Step 5: Run the unit tests

In the Project panel open `app/src/test/java/com/tyrescan/app/navigation/AppModeTest`, right-click it and choose **Run 'AppModeTest'**. Five tests should pass. Do not assume they pass until you see the result. Result for Version 0.1.0: `[TO BE CONFIRMED]`.

### Step 6: Check by hand

1. The welcome screen appears with the tyre symbol, the name and the version number.
2. **Get started** opens a screen with two mode cards.
3. **Consumer Mode** opens a placeholder dashboard. **Change mode** returns to the mode screen.
4. **Professional Mode** opens its own placeholder dashboard. **Change mode** returns.
5. The Back button from the mode screen returns to the welcome screen.

**Emulator result (2026-11-28, Medium Phone API 37.0):** the project owner confirmed that the app launches, the welcome screen appears, mode selection works, and the Consumer and Professional placeholder dashboards both open. The behaviour of the **Change mode** button and the Back button was not recorded as confirmed: `[TO BE CONFIRMED]`. Individual welcome-screen details (tyre symbol, version number) were not recorded separately: `[TO BE CONFIRMED]`.

### What works and what does not (Version 0.1.0)

| Area | Status |
|---|---|
| Welcome screen, dark theme, tyre symbol | Built and run on emulator; welcome screen confirmed to appear (see Step 6) |
| Consumer and Professional mode selection | Built and run on emulator; manually confirmed (see Step 6) |
| Placeholder dashboard for each mode | Built and run on emulator; manually confirmed (see Step 6) |
| Unit tests (`AppModeTest`) | `[TO BE CONFIRMED]` |
| Camera, tyre or vehicle records, inspections, OCR, tread-depth entry, database, accounts, reports | Not implemented |
| Gradle wrapper scripts (`gradlew`) | Not included. Android Studio does not need them. |
