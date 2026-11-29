# tempSU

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
