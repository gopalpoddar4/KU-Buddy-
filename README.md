# KU Buddy

**KU Buddy** is an Android application built with **Kotlin** and **Jetpack Compose** to help students quickly access semester-wise study materials, exam news, video resources, and university notices in one place, with local caching for offline access.

---

## About the Project

Students often rely on scattered links and messaging groups to find notes, syllabi, set papers, and previous year question papers (PYQs). KU Buddy organizes these resources by semester and category, displays university notices on a central dashboard, and provides a distraction-free in-app PDF viewer with offline caching.

- **Package / Application ID**: `in.gopalpoddar.kubuddy_app`
- **Minimum SDK**: Android 9 (API 28)
- **Target / Compile SDK**: Android 16 (API 36)
- **Current Version**: `7.0` (`versionCode = 7`)

---

## Key Features

- **Semester Onboarding & Reactive Switching**: First-time users select their semester (`1`–`6`), persisted locally in Preferences DataStore. Users can switch semesters at any time from the Home menu or Settings, and the Home dashboard updates immediately without restarting the app.
- **Categorized Study Resources**: Home dashboard grid providing quick access to six academic sections:
  - **Notes**
  - **Syllabus**
  - **Set Paper**
  - **Video**
  - **Exam News**
  - **PYQ** (Previous Year Questions)
- **Expandable Subject Lists**: Collapsible subject cards listing individual documents or video links for the active semester and category.
- **In-App PDF Viewer**:
  - Downloads PDFs on demand and caches them in internal app storage.
  - Validates downloaded files (`%PDF` header and minimum file size) before rendering.
  - Page-by-page viewing using Android's `PdfRenderer` with swipe navigation, `Prev` / `Next` controls, and pinch-to-zoom / pan gestures.
  - Protects displayed study material from screenshots/screen recording using `WindowManager.LayoutParams.FLAG_SECURE`.
- **Video Playback Integration**: Opens video links directly in the YouTube app (`vnd.youtube:`) with an automatic web browser fallback.
- **University Notice Board**: Displays the latest notice fetched from Firebase Realtime Database with local caching and offline fallback.
- **Push Notifications**: Receives data-payload notifications via Firebase Cloud Messaging (FCM) and requests `POST_NOTIFICATIONS` permission on Android 13+ (API 33+).
- **Settings & Utilities**: Manual study-material cache refresh, WhatsApp app sharing dialog, direct feedback email launcher, and automatic light/dark Material 3 theme using the Poppins font family.

---

## Screenshots

> Add real app screenshots in a `docs/screenshots/` folder and link them below.

| Semester Selection | Home Dashboard | Study Material List | PDF Viewer | Settings |
| :---: | :---: | :---: | :---: | :---: |
| *Screenshot placeholder* | *Screenshot placeholder* | *Screenshot placeholder* | *Screenshot placeholder* | *Screenshot placeholder* |

---

## Tech Stack

| Category | Technology / Library | Version |
| :--- | :--- | :--- |
| **Language** | Kotlin | `2.0.21` |
| **Build System** | Android Gradle Plugin (AGP) | `8.13.2` |
| **UI Toolkit** | Jetpack Compose + Material 3 (Compose BOM) | `2024.09.00` |
| **Compose Extensions** | Compose Foundation (`1.10.6`), Material Icons Extended (`1.7.8`) | — |
| **Navigation** | Navigation Compose (`navigation-compose`, `navigation-runtime-ktx`) | `2.9.7` |
| **Architecture & State** | AndroidX Lifecycle (`lifecycle-runtime-ktx`, `StateFlow`, `viewModelFactory`) | `2.6.1`+ |
| **Async** | Kotlin Coroutines + `kotlinx-coroutines-play-services` | `1.7.3` |
| **Local Database** | Room (`room-runtime`, `room-ktx`, `room-compiler` via `kapt`) | `2.6.1` |
| **Preferences** | Preferences DataStore | `1.2.1` |
| **Backend & Messaging** | Firebase Realtime Database (`22.0.1`), Firebase Cloud Messaging (`25.0.1`) | — |
| **Splash Screen** | AndroidX Core SplashScreen | `1.0.1` |
| **PDF Rendering** | Android Framework `PdfRenderer` | Platform API |
| **Testing** | JUnit (`4.13.2`), AndroidX JUnit (`1.3.0`), Espresso (`3.7.0`), Compose UI Test | — |

---

## Architecture

KU Buddy follows **MVVM (Model-View-ViewModel)** paired with pragmatic **Clean Architecture** boundaries suited to a focused single-module app:

- **Domain Layer (`domain/`)**: Contains pure Kotlin models (`ParentModel`, `ChildModel`) and repository interfaces (`StudyMaterialRepository`, `NoticeRepository`, `UserPreferencesRepository`) without Android framework or database dependencies.
- **Data Layer (`data/`)**: Implements the domain repository interfaces (`StudyMaterialRepositoryImpl`, `NoticeRepositoryImpl`, `UserPreferencesRepositoryImpl`) and encapsulates Firebase Realtime Database (`RemoteDataSource`), Preferences DataStore (`LocalDataSource`), and Room (`AppDatabase`, `StudyMaterialDao`, `StudyMaterialEntity`, `StudyMaterialMapper`).
- **Presentation Layer (`screen/`, `navigation/`, `common/`, `ui/theme/`)**: Jetpack Compose UI screens, `StateFlow`-backed ViewModels (`HomeViewModel`, `ListViewModel`, `SemesterSelectionViewModel`, `SettingViewModel`, `SplashViewModel`), and Compose navigation (`NavGraph`, `Routes`).
- **Manual Dependency Injection (`di/`)**: `KUBuddyApplication` initializes a single `AppContainer` instance that lazily creates and shares Firebase, Room, DataStore, and repository instances. ViewModels receive repository interfaces via Jetpack's `viewModelFactory { initializer { ... } }` without third-party DI frameworks (no Hilt/Dagger/Koin).

---

## Project Structure

```text
app/src/main/java/in/gopalpoddar/kubuddy_app/
├── KUBuddyApplication.kt
├── MainActivity.kt
├── di/
│   └── AppContainer.kt
├── core/
│   └── util/
│       └── AppIntentUtils.kt
├── domain/
│   ├── model/
│   │   ├── ChildModel.kt
│   │   └── ParentModel.kt
│   └── repository/
│       ├── NoticeRepository.kt
│       ├── StudyMaterialRepository.kt
│       └── UserPreferencesRepository.kt
├── data/
│   ├── local/
│   │   ├── datastore/
│   │   │   ├── DataStoreManage.kt
│   │   │   ├── LocalDataSource.kt
│   │   │   └── PreferencesKeys.kt
│   │   └── db/
│   │       ├── AppDatabase.kt
│   │       ├── dao/StudyMaterialDao.kt
│   │       ├── entity/StudyMaterialEntity.kt
│   │       └── mapper/StudyMaterialMapper.kt
│   ├── remote/
│   │   └── RemoteDataSource.kt
│   └── repository/
│       ├── NoticeRepositoryImpl.kt
│       ├── StudyMaterialRepositoryImpl.kt
│       └── UserPreferencesRepositoryImpl.kt
├── navigation/
│   ├── NavGraph.kt
│   └── Routes.kt
├── notification/
│   ├── FirebaseMessaging.kt
│   └── NotificationPermissionScreen.kt
├── common/
│   ├── ChangeSemester.kt
│   ├── HeaderText.kt
│   └── ShareApp.kt
├── screen/
│   ├── home/
│   │   ├── GridItemModel.kt
│   │   ├── HeaderHomeScreen.kt
│   │   ├── HomeScreen.kt
│   │   ├── HomeTopRightMenu.kt
│   │   ├── HomeUiState.kt
│   │   ├── HomeViewModel.kt
│   │   └── NoticeHomeScreen.kt
│   ├── list/
│   │   ├── HeaderListScreen.kt
│   │   ├── ListScreen.kt
│   │   ├── ListUiState.kt
│   │   └── ListViewModel.kt
│   ├── onboarding/
│   │   ├── SemesterSelectionScreen.kt
│   │   ├── SemesterSelectionUiState.kt
│   │   └── SemesterSelectionViewModel.kt
│   ├── pdf/
│   │   ├── PdfScreen.kt
│   │   └── PdfView.kt
│   ├── settings/
│   │   ├── SettingScreen.kt
│   │   ├── SettingsHeader.kt
│   │   └── SettingViewModel.kt
│   └── splash/
│       ├── SplashUiState.kt
│       └── SplashViewModel.kt
└── ui/
    └── theme/
        ├── Color.kt
        ├── Theme.kt
        └── Type.kt
```

---

## Data Flow

1. **App Startup & Routing**: `MainActivity` obtains `AppContainer` from `KUBuddyApplication` and uses `SplashViewModel` to check the saved semester in `UserPreferencesRepository`. If unset (`"0"`), the app starts at `SemesterSelectionScreen`; otherwise it navigates directly to `HomeScreen`.
2. **Home Dashboard**: `HomeViewModel` collects `observeSemester()` (`Flow<String>`) from `UserPreferencesRepository` and fetches the notice from `NoticeRepository`, exposing a single `StateFlow<HomeUiState>` observed lifecycle-aware by `HomeScreen`.
3. **Study Materials**: `ListViewModel` requests `StudyMaterialRepository.getStudyMaterial(materialType, semester)`. `StudyMaterialRepositoryImpl` coordinates `StudyMaterialDao` (Room), `LocalDataSource` (DataStore timestamp), and `RemoteDataSource` (Firebase RTDB) and maps entities to `List<ParentModel>` (`ListUiState`).
4. **PDF Viewing**: Selecting a document navigates to `PDFScreen` with URI-encoded `pdfKey` and `pdfName` route arguments. `PDFScreen` checks internal disk cache or downloads the PDF, then renders pages using `PdfView` (`PdfRenderer`).

---

## Offline Support & Caching

- **Study Material Cache (Room + DataStore)**:
  - Fetched study material items are persisted in Room (`kubuddy_db`, table `study_material`) keyed by `type` and `semester`.
  - A 2-hour cache window (`STUDY_MATERIAL_TIME`) is stored in Preferences DataStore (`user_prefs`). Within 2 hours, `ListScreen` loads cached data from Room without hitting Firebase; users can also manually clear the cache via **Settings → Refresh study material**.
- **Notice Cache (DataStore)**:
  - The university notice and its timestamp (`NOTICE`, `NOTICE_TIME`) are stored in DataStore with a 2-hour expiration window.
  - The cache timestamp is updated only after a successful Firebase response; if a refresh fails offline, `NoticeRepositoryImpl` falls back to the previously cached notice.
- **PDF Disk Cache**:
  - Downloaded PDFs are cached in `context.filesDir/pdfs/<url-hash>.pdf` after verifying file size (`> 50 KB`) and a valid `%PDF` file header. Re-opening a previously viewed PDF loads directly from local storage.

---

## Firebase Integration

KU Buddy currently integrates two Firebase services:

1. **Firebase Realtime Database**:
   - Reads the top-level `"notice"` string for university announcements.
   - Reads study materials structured by `<materialType>/<semester>/<subject>/<item>/pdfurl` (e.g., `notes/sem1/...`).
2. **Firebase Cloud Messaging (FCM)**:
   - `FirebaseMessaging` (`FirebaseMessagingService`) processes incoming `data` payloads (`title` and `body`) and displays notifications on channel `"KUBUDDY"`.

> **Note**: Firebase Authentication is not used; onboarding and semester persistence are handled locally via Preferences DataStore. Local Firebase configuration (`app/google-services.json`) is excluded from version control via `.gitignore`.

---

## Getting Started

### Prerequisites

- **Android Studio** (supporting AGP `8.13.2` and Kotlin `2.0.21`)
- **JDK 11** or higher
- **Android SDK** with Platform 36 (`compileSdk = 36`, `minSdk = 28`)
- A Firebase project with **Realtime Database** and **Cloud Messaging** enabled

### Setup

1. Clone the repository:
   ```bash
   git clone <your-repository-url>
   cd KUBuddy2
   ```
2. Add your own Firebase configuration file at:
   ```text
   app/google-services.json
   ```
   *(This file is gitignored and intentionally not committed to the repository.)*
3. *(Optional, for signed release builds)* Provide keystore properties in `local.properties` (also gitignored) or as environment variables:
   - `KUBUDDY_STORE_FILE` (defaults to `kubuddy.jks` inside `app/`)
   - `KUBUDDY_STORE_PASSWORD`
   - `KUBUDDY_KEY_ALIAS`
   - `KUBUDDY_KEY_PASSWORD`

   Debug builds work without release signing credentials.

---

## Build & Run

### Android Studio

1. Open the `KUBuddy2` directory in Android Studio.
2. Wait for Gradle sync to finish.
3. Select an Android emulator or physical device (Android 9 / API 28+) and click **Run**.

### Command Line

```bash
# Build debug APK
./gradlew assembleDebug

# Run local unit tests
./gradlew testDebugUnitTest

# Compile Android instrumented test sources
./gradlew compileDebugAndroidTestKotlin
```

On Windows PowerShell, use `.\gradlew.bat` instead of `./gradlew`.

---

## Future Improvements

The following improvements were identified during an architectural audit of the current codebase and are **planned** (not yet implemented):

- **PDF Layer Separation**: Extract PDF downloading, disk caching, and validation out of `PdfScreen.kt` into a `PdfRepository`, `PdfViewModel`, and `PdfUiState` with proper error/retry UI, and move `PdfRenderer` operations onto `Dispatchers.IO`.
- **Per-Category Study Material Cache Expiration**: Track cache timestamps per `(materialType, semester)` instead of using a single global timestamp, and avoid clearing all cached Room rows before a remote fetch succeeds offline.
- **Presentation Package Consolidation**: Group `MainActivity`, `screen/`, `navigation/`, `common/`, `NotificationPermissionScreen`, and `ui/theme/` under a unified `presentation/` package and handle edge-to-edge system bar insets consistently.
- **UX & Notification Refinements**: Add visual feedback when clearing cache in Settings, add a generic `Intent.createChooser` fallback for sharing, and use unique notification IDs in `FirebaseMessaging`.
- **Automated Test Coverage**: Add unit tests for repositories (`NoticeRepositoryImpl`, `StudyMaterialRepositoryImpl`), `StudyMaterialMapper`, and ViewModels (`HomeViewModel`, `ListViewModel`, `SemesterSelectionViewModel`).

---

## License

No license has been specified for this repository yet.
