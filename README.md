# Tandem

<p align="center">
  Kotlin Multiplatform task manager built with Compose, Material 3 Adaptive, and Room.
</p>

<p align="center">
  <img alt="Kotlin" src="https://img.shields.io/badge/Kotlin-2.3.20-7F52FF?logo=kotlin&logoColor=white">
  <img alt="Compose Multiplatform" src="https://img.shields.io/badge/Compose-1.10.3-4285F4">
  <img alt="AGP" src="https://img.shields.io/badge/AGP-8.11.2-34A853">
  <img alt="Android SDK" src="https://img.shields.io/badge/Android%20SDK-min%2024%20%7C%20target%2036-3DDC84?logo=android&logoColor=white">
  <img alt="Targets" src="https://img.shields.io/badge/Targets-Android%20%2B%20JVM-0A66C2">
</p>

---

## Why this project

Tandem is a Kotlin Multiplatform app module (`composeApp`) with shared UI and domain logic in `commonMain`, plus platform-specific entry points for Android and Desktop (JVM).

## Highlights

- Shared Compose UI in `composeApp/src/commonMain/kotlin`
- Adaptive list/detail app shell via Material 3 Adaptive
- Local persistence with Room + bundled SQLite driver
- JSON support with Kotlinx Serialization
- Date/time support with Kotlinx Datetime

## Platform matrix

| Platform | Status | Entry point | Run command |
| --- | --- | --- | --- |
| Android | Enabled | `composeApp/src/androidMain/kotlin/com/techqquantum/tandem/MainActivity.kt` | `./gradlew :composeApp:assembleDebug` |
| Desktop (JVM) | Enabled | `composeApp/src/jvmMain/kotlin/com/techqquantum/tandem/main.kt` | `./gradlew :composeApp:run` |
| JS / Wasm / Web | Source folders exist, target not enabled in Gradle | `composeApp/src/jsMain`, `composeApp/src/wasmJsMain`, `composeApp/src/webMain` | N/A |

> Note: current enabled targets come from `composeApp/build.gradle.kts` (`androidTarget`, `jvm()`).

## Prerequisites

- Linux with `bash`
- JDK 17 (recommended for AGP 8.x toolchains)
- Android SDK installed (compile/target 36, min 24)
- Android Studio or IntelliJ IDEA with Kotlin/Compose support

## Quick start

```bash
./gradlew :composeApp:build
```

## Common commands

| Task | Command |
| --- | --- |
| Build everything | `./gradlew :composeApp:build` |
| Run desktop app | `./gradlew :composeApp:run` |
| Build Android debug APK | `./gradlew :composeApp:assembleDebug` |
| Install Android debug APK (device/emulator connected) | `./gradlew :composeApp:installDebug` |
| Run tests | `./gradlew :composeApp:test` |
| Clean module outputs | `./gradlew :composeApp:clean` |

## Project structure

```text
composeApp/
  src/
    commonMain/   # Shared UI, view models, repository, data contracts
    androidMain/  # Android activity + Android Room builder
    jvmMain/      # Desktop entry point
    jsMain/       # Present in repo (not enabled target)
    wasmJsMain/   # Present in repo (not enabled target)
    webMain/      # Present in repo (not enabled target)
```

## Tech stack

- Compose Multiplatform
- Material 3 + Material 3 Adaptive
- Room + SQLite bundled
- Kotlinx Serialization (JSON)
- Kotlinx Datetime

Version catalog: `gradle/libs.versions.toml`

## Keeping docs in sync

When platform targets change, update both:

- `composeApp/build.gradle.kts`
- `README.md`
