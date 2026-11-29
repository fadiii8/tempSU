# tempSU

**tempSU** is a modern, Material 3 Jetpack Compose Android application designed for temporary-root session management, device compatibility inspection, and system diagnostics.

> **Demonstration Mode Notice:** tempSU ships with a decoupled `RootEngine` abstraction and a built-in `DemoRootEngine`. It does **not** include any exploit payloads, privilege escalation mechanisms, or security bypasses. Any action requiring a privileged root backend clearly displays an unavailable/demonstration status.

## Features

- **Material 3 & Material You Design**: Dark theme by default with optional Light theme, System theme sync, and Android 12+ Dynamic Color support.
- **Dashboard**: Real-time device summary (model, Android version, kernel version, CPU architecture), root session status, live demonstration session timer, compatibility indicator, and quick-action cards.
- **Compatibility**: Structured hardware/software compatibility matrix with simulated backend verification status.
- **Device Info**: Detailed inspection of Build properties, SoC/ABI support, memory metrics, security patch level, and kernel version.
- **Diagnostics**: Interactive diagnostic suite with live log viewer, severity filtering, and shareable diagnostic reports.
- **Settings & About**: Theme controls, Material You toggle, demonstration mode preferences, and developer/architecture information.
- **Clean Architecture (MVVM + Repository)**: Decoupled `RootEngine` interface ready to be wired to a separately developed, authorized backend.

## Tech Stack

- **Language**: Kotlin
- **UI**: Jetpack Compose + Material 3
- **Architecture**: MVVM + Repository Pattern + Kotlin Coroutines & StateFlow
- **Min SDK**: 26 (Android 8.0)
- **Target SDK**: 35 (Android 15)
- **Java**: 17

## Building Locally

1. Open the project in **Android Studio** (Ladybug or newer).
2. Let Gradle sync (uses Gradle 8.9 and AGP 8.7.2).
3. Run `./gradlew assembleDebug` (or `gradle assembleDebug` if Gradle is installed globally).

## GitHub Actions CI

Every push or pull request to `main`/`master` automatically runs `.github/workflows/build-apk.yml` to compile `app-debug.apk` and publish it as a downloadable workflow artifact (`tempSU-debug-apk`).

## Developer

- **Developer**: [@whoisfadi](https://github.com/whoisfadi)
- **Package**: `dev.whoisfadi.tempsu`
- **License**: MIT
