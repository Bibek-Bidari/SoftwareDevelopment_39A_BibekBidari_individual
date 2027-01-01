# Bizora Android

Native Android mobile application for **Bizora** — an all-in-one business management platform for retail shops, wholesalers, pharmacies, and service businesses.

---

## Tech Stack

- **Language & Build:** Kotlin (`2.2.10`), Android Gradle Plugin (`9.4.1`), Gradle Version Catalog, `minSdk 31`, `targetSdk 37`
- **UI:** Jetpack Compose (Material 3, Compose BOM `2026.02.01`), Navigation Compose (`2.9.0`), Material Icons Extended
- **Architecture:** MVVM + Repository pattern (`model`, `repository`, `viewmodel`, `view`, `ui/theme`, `utils`)
- **Networking & Media:** OkHttp (`4.12.0`), Coil 3 (`3.3.0`), DataStore Preferences (`1.1.4`), Coroutines Play Services (`1.10.2`), Kotlin Serialization (`1.8.1`)
- **Testing:** JUnit 4, Compose UI Test

---

## Folder Structure

```text
app/src/main/java/com/bibekbidari/bizora/
├── BizoraApplication.kt        # Application entry point initializing AppContainer
├── model/                      # Domain models & roles (Role, ...)
├── repository/                 # Repository interfaces & implementations
├── ui/
│   └── theme/                  # Color, Shape, Type, Theme (BizoraTheme)
├── utils/                      # AppConfig, AppContainer, AppResult, CurrencyFormatter, Permissions, UiState, Validators
├── view/
│   ├── MainActivity.kt         # Single-Activity Compose entry point
│   ├── components/             # Reusable Compose components & BrandLogo
│   ├── navigation/             # Type-safe Routes, BottomNavBar, BizoraNavHost
│   └── *Screen.kt              # Compose screens
└── viewmodel/                  # Screen ViewModels & UI state holders
```

---

## Setup & Configuration

1. Open the project in Android Studio (AGP `9.4.1+`, JDK `17+`).
2. Add local Cloudinary config keys to `local.properties` (never commit secrets):

```properties
CLOUDINARY_CLOUD_NAME=<your-cloud-name>
CLOUDINARY_UPLOAD_PRESET=<your-unsigned-upload-preset>
```

3. For Firebase integration, place `google-services.json` inside `app/` (ignored by `.gitignore`).

---

## Build & Test

```powershell
.\gradlew.bat testDebugUnitTest
.\gradlew.bat assembleDebug
```
