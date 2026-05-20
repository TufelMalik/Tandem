# Tandem 🚲

<p align="center">
  <strong>Digital Curator for your tasks and time.</strong><br>
  Built with Kotlin Multiplatform, Compose Multiplatform, and Material 3.
</p>

<p align="center">
  <img alt="Kotlin" src="https://img.shields.io/badge/Kotlin-2.3.20-7F52FF?logo=kotlin&logoColor=white">
  <img alt="Compose Multiplatform" src="https://img.shields.io/badge/Compose-1.10.3-4285F4">
  <img alt="AGP" src="https://img.shields.io/badge/AGP-8.11.2-34A853">
  <img alt="Android SDK" src="https://img.shields.io/badge/Android%20SDK-min%2024%20%7C%20target%2036-3DDC84?logo=android&logoColor=white">
</p>

---

## ✨ Overview

Tandem is a modern task manager and productivity suite designed to help you curate your daily intentions. It features a unique **Neumorphic design language** ("Digital Curator") and runs seamlessly on **Android** and **Desktop (JVM)**.

## 🚀 Key Features

- **✅ Today's Intentions**: Focus on what matters most each day with a dedicated "Today" view.
- **📅 Visual Calendar**: Plan your week and stay ahead of deadlines.
- **🧠 Focus Flow**: Integrated sessions for Deep Work and Review Notes to boost productivity.
- **🎨 Neumorphic UI**: A tactile and elegant "Digital Curator" interface built with custom Compose modifiers.
- **🔄 Sync Engine**: (In Progress) Built-in synchronization to keep your data consistent across devices.
- **📱 Multi-Platform**: Shared business logic and UI across Android and Desktop.

## 🛠️ Tech Stack

- **[Kotlin Multiplatform](https://kotlinlang.org/docs/multiplatform.html)**: Shared core logic.
- **[Compose Multiplatform](https://www.jetbrains.com/lp/compose-multiplatform/)**: Shared UI components.
- **[Material 3](https://m3.material.io/)**: Adaptive and modern design system.
- **[Koin](https://insert-koin.io/)**: Dependency injection.
- **[Kotlinx Datetime](https://github.com/Kotlin/kotlinx-datetime)**: Multiplatform date and time handling.
- **[Navigation Compose](https://developer.android.com/jetpack/compose/navigation)**: Fluid screen transitions.

## 📂 Project Structure

```text
composeApp/
  src/
    commonMain/   # Shared UI, ViewModels, Repositories, and Domain logic
    androidMain/  # Android-specific entry point and configurations
    jvmMain/      # Desktop (JVM) entry point
    jsMain/       # JavaScript/Wasm targets (In progress)
```

## 🚦 Getting Started

### Prerequisites

- **JDK 17** (Recommended)
- **Android SDK** (Compile/Target 36, Min 24)
- **Android Studio** or **IntelliJ IDEA**

### Quick Start

```bash
# Build the entire project
./gradlew :composeApp:build

# Run the Desktop application
./gradlew :composeApp:run

# Install on an Android device
./gradlew :composeApp:installDebug
```

## 🛠️ Common Commands

| Task | Command |
| :--- | :--- |
| **Build Project** | `./gradlew :composeApp:build` |
| **Run Desktop** | `./gradlew :composeApp:run` |
| **Assemble Android APK** | `./gradlew :composeApp:assembleDebug` |
| **Run Tests** | `./gradlew :composeApp:test` |
| **Clean Project** | `./gradlew :composeApp:clean` |

---

## 📝 Maintenance

When platform targets or dependencies change, remember to update:
1. `composeApp/build.gradle.kts`
2. `gradle/libs.versions.toml`
3. This `README.md`

<p align="center">
  Built with ❤️ by Techqquantum
</p>
