# Bizora Android

Android mobile application for Bizora, a business management app built with Kotlin and Jetpack Compose.

## Tech Stack

- Kotlin and Jetpack Compose (Material 3)
- MVVM architecture with Repository pattern
- Navigation Compose, OkHttp, Coil, and DataStore
- Firebase and Cloudinary configuration support
- JUnit 4 for unit tests

## Project Structure

```text
app/src/main/java/com/bibekbidari/bizora/
├── model/          Data models and user roles
├── repository/     Base repository and data layer
├── ui/theme/       App colors, typography, shapes, and theme
├── utils/          Config, validation, permissions, and helpers
├── view/           Compose screens, components, and navigation
├── viewmodel/      Base ViewModel and UI state holders
└── BizoraApplication.kt
```

## Build and Test

Run unit tests:

```powershell
.\gradlew.bat testDebugUnitTest
```

Build the debug APK:

```powershell
.\gradlew.bat assembleDebug
```
