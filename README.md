# DevForge AI

Native Android foundation for an autonomous AI developer platform.

## Current implementation status
This repository was initially empty except for a one-line README. This increment adds:
- Kotlin + Jetpack Compose + Material 3 Android app
- MVVM presentation layer and domain/data package boundaries
- Hilt dependency injection
- Room-backed task history
- Build, Tasks and Settings starter screens
- Android CI workflow

**This is a foundation milestone, not a production-complete autonomous developer platform.** AI provider adapters, encrypted credential storage, agent registry, planning/execution workers, GitHub OAuth, remote build runner, test orchestration, pause/resume/cancel and end-to-end verification remain to be implemented and tested.

## Requirements
- Android Studio with JDK 17
- Android SDK Platform 36
- Gradle 8.13 or compatible distribution

## Build
Open this repository in Android Studio and sync Gradle, then run the app on an API 26+ device/emulator.

On a machine with Gradle installed:
    gradle :app:assembleDebug
    gradle :app:testDebugUnitTest

## Configuration
No provider key is hardcoded. Provider configuration and encrypted key storage are not implemented yet; do not place API keys in source files or commit them.

## Known limitations
- Tasks are currently persisted as queued records; no AI task execution is wired yet.
- No APK build artifact is claimed until CI completes successfully.
- Android builds are expected to run on a remote CI/build runner rather than on-device.
- This release intentionally excludes cybersecurity and penetration-testing features, as requested.
