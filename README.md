# tempSU

<<<<<<< HEAD
**tempSU** is a lightweight, original Android temporary-root management application built with **Kotlin**, **Jetpack Compose**, and **Material 3**, featuring a custom **Liquid Glass** interface.

It is inspired by the open-source [DFRoot](https://github.com/diabl0w/DFRoot) project's user-facing workflow and SU-manager-agnostic temporary-root management concepts, while maintaining a strictly safe, modular architecture with no vulnerability exploitation, no privilege-escalation payloads, and no simulated root states.

## Identity & Specifications

- **Application Name:** tempSU
- **Developer:** `@whoisfadi`
- **Package Name:** `dev.whoisfadi.tempsu`
- **Language:** Kotlin 2.0
- **UI Framework:** Jetpack Compose + Material 3
- **Minimum SDK:** 26 (Android 8.0)
- **Target / Compile SDK:** 35 (Android 15)
- **Java Toolchain:** JDK 17
- **ABI Focus:** `arm64-v8a`
- **License:** GNU General Public License v2.0 (GPL-2.0)

## Architecture

- **Main Screen:** `tempSU` branding, current application status, backend connection status, temporary-root session status, primary action controls, and clear error/status feedback.
- **Settings:** Theme selection (Dark default, Light, System), basic session preferences (auto-verify on launch, start-on-boot preference), and diagnostic logging toggle.
- **About:** App version, developer (`@whoisfadi`), credits (`diabl0w/DFRoot`), and GPL-2.0 open-source license details.
- **Clean Backend Abstraction (`TempSuBackend`):**
  - Clearly distinguishes `DISCONNECTED`, `CONNECTING`, `CONNECTED`, `NOT_VERIFIED`, `VERIFYING`, `VERIFIED_AUTHORIZED`, and `VERIFICATION_FAILED`.
  - Ships with `DefaultStubBackend`, an honest, non-privileged reference implementation that never fakes root access. Authorized external backends can implement `TempSuBackend` and be wired into `AppContainer`.

## Building

### Android Studio
1. Open the `tempSU` directory in Android Studio (Ladybug or newer recommended).
2. Ensure JDK 17 is selected under **Settings > Build, Execution, Deployment > Build Tools > Gradle**.
3. Sync Gradle and run **Build > Build Bundle(s) / APK(s) > Build APK(s)**.

### Command Line (with Gradle 8.9 installed)
```bash
gradle assembleDebug
```
The debug APK is generated at `app/build/outputs/apk/debug/app-debug.apk`.

## GitHub Actions CI

Every push or pull request to `main` or `master` (or a manual `workflow_dispatch`) triggers `.github/workflows/android-debug.yml`, which runs unit tests, builds `app-debug.apk`, and uploads the `tempSU-debug-apk` artifact.

## License & Credits

- Licensed under the **GNU General Public License v2.0 (GPL-2.0)**. See [LICENSE](LICENSE).
- Inspired by [diabl0w/DFRoot](https://github.com/diabl0w/DFRoot).
=======
**tempSU** is a temporary-root session management Android application built with **Kotlin**, **Jetpack Compose**, and **Material 3**.

Developed by **@whoisfadi** (`dev.whoisfadi.tempsu`).

## Overview

tempSU provides a clean, modular session-management shell for ephemeral (boot-scoped) root workflows. It strictly separates:

- **Application UI & Navigation** (`ui`, `screens`)
- **Device Compatibility Evaluation** (`compatibility`)
- **Root Session Lifecycle** (`session`)
- **Diagnostics & Logging** (`diagnostics`)
- **Backend Abstraction** (`domain.backend.RootBackend` & `data.backend.DisconnectedRootBackend`)

> **Important:** tempSU does **not** include vulnerability exploits, exploit payloads, privilege escalation, or security bypasses. Until an independently developed and authorized `RootBackend` provider is connected, the app clearly reports **`BACKEND NOT CONNECTED`** and keeps backend-dependent actions disabled.

## Features

- **Dashboard**: Central temporary-root session card, `tempSU` branding, device model, Android version, kernel version, CPU architecture, backend connection status, root session status, and last status check.
- **Session Lifecycle**: Explicit status states:
  - `BACKEND NOT CONNECTED`
  - `NOT CHECKED`
  - `NOT HOOKED`
  - `HOOKED — ROOT NOT CONFIRMED`
  - `ROOTED — ONLY WHEN VERIFIED BY AN AUTHORIZED BACKEND`
  - `SESSION ENDED`
- **Compatibility**: Read-only platform, ABI, kernel, security patch, and backend readiness checks.
- **Diagnostics**: Filterable application logs (`Backend`, `Session`, `Compatibility`, `System`), one-tap clipboard export, and backend connection diagnostics.
- **Settings & About**: Theme mode (Dark / Light / System), Material You Dynamic Color (API 31+), animation preferences, session preferences persisted via Jetpack DataStore, and open-source licenses.

## Tech Stack

- **Language**: Kotlin 2.0.21 (Java 17)
- **UI**: Jetpack Compose + Material 3 (deep charcoal dark theme)
- **Architecture**: MVVM + Repository Pattern + Kotlin Coroutines & `StateFlow`
- **Navigation**: Jetpack Compose Navigation
- **Persistence**: Jetpack DataStore Preferences
- **SDK**: `minSdk = 26`, `targetSdk = 35`, `compileSdk = 35`

## Building

Open the project in **Android Studio** (Ladybug or newer) and sync Gradle, or build from the command line with Gradle 8.9+:

```bash
gradle assembleDebug
```

The debug APK is generated at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## GitHub Actions

The workflow at `.github/workflows/android-build.yml` automatically runs unit tests (`gradle testDebugUnitTest`) and builds the debug APK (`gradle assembleDebug`) on pushes and pull requests to `main`/`master`, uploading `tempSU-debug-apk` as a workflow artifact.

## License

MIT License — see [LICENSE](LICENSE).
>>>>>>> 71bf46a1dc25c38d9e89c14e39e02f486b25cb8a
