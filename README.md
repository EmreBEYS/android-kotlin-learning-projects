# Android & Kotlin Learning Projects

A collection of Android applications and weekly exercises I built while learning mobile application development with **Kotlin** and **Android Studio**.

This repository documents my progress from basic screens and navigation to Jetpack Compose, fragments, Google Maps, Room persistence, authentication flows, RecyclerView, and multi-screen applications.

## Highlights

- **18 build-verified Android projects**
- Kotlin-based source code
- Both XML layouts and Jetpack Compose
- Room database examples
- Google Maps integration
- Login, registration, splash, navigation, and CRUD flows
- Gradle Kotlin DSL

## Featured Projects

| Project | What it demonstrates | Technologies |
|---|---|---|
| [LabSinavTaslak](projects/LabSinavTaslak) | A multi-screen CRUD application with list, add, and detail flows | Kotlin, Room, RecyclerView, XML |
| [12HaftaGoogleMaps](projects/12HaftaGoogleMaps) | An Android map implementation | Kotlin, Google Maps SDK, Fragments |
| [12HaftaRoomDatabase](projects/12HaftaRoomDatabase) | Local persistence with Room | Kotlin, Room, KSP |
| [odev2](projects/odev2) | Splash, login, registration, and home-screen flow | Kotlin, Fragments, ViewPager2, XML |
| [HesapMakinesi1](projects/HesapMakinesi1) | A functional calculator application | Kotlin, XML |
| [MyApplication](projects/MyApplication) | A collection of Compose exercises from several course weeks | Kotlin, Jetpack Compose, Material 3 |

## All Projects

| Directory | Focus | UI approach | Build status |
|---|---|---|---|
| [10haftaDERS](projects/10haftaDERS) | Compose practice | Jetpack Compose | Passing |
| [10haftaders2](projects/10haftaders2) | Basic Android and student model | XML | Passing |
| [10haftaders22](projects/10haftaders22) | Single-screen Android exercise | XML | Passing |
| [11haftaders1](projects/11haftaders1) | Single-screen Android exercise | XML | Passing |
| [12Hafta2](projects/12Hafta2) | Maps exercise | XML + Fragment | Passing |
| [12HaftaGoogleMaps](projects/12HaftaGoogleMaps) | Google Maps | XML + Fragment | Passing |
| [12HaftaRoomDatabase](projects/12HaftaRoomDatabase) | Room database | XML | Passing |
| [8haftaders1](projects/8haftaders1) | Multi-activity navigation | XML | Passing |
| [8haftaders2](projects/8haftaders2) | Fragment fundamentals | XML + Fragment | Passing |
| [8haftadersnotu](projects/8haftadersnotu) | Compose notes and exercises | Jetpack Compose | Passing |
| [HesapMakinesi1](projects/HesapMakinesi1) | Calculator | XML | Passing |
| [ILKDERS](projects/ILKDERS) | Android fundamentals | XML | Passing |
| [LabSinavTaslak](projects/LabSinavTaslak) | CRUD and local persistence | XML | Passing |
| [MyApplication](projects/MyApplication) | Multi-week Compose exercises | Jetpack Compose | Passing |
| [MyApplication2](projects/MyApplication2) | Basic Android exercise | XML | Passing |
| [Odev](projects/Odev) | Compose assignment | Jetpack Compose | Passing |
| [ders1](projects/ders1) | Compose fundamentals | Jetpack Compose | Passing |
| [odev2](projects/odev2) | Authentication-style UI flow | XML + Fragments | Passing |

## Running a Project

Each directory under `projects/` is an independent Android Studio project.

1. Clone this repository.
2. Open the project directory you want to explore in Android Studio.
3. Allow Gradle synchronization to finish.
4. Run the app on an emulator or Android device.

The projects currently target Android SDK 36. Android Studio's bundled JDK 21 is recommended.

### Google Maps note

The Maps samples contain a safe `YOUR_API_KEY` placeholder. Add your own restricted Google Maps API key locally before running map functionality. Never commit real API keys to source control.

## Build Verification

All projects listed here produced a debug APK with `assembleDebug` during the repository audit on **August 13, 2026**. Build output, IDE settings, local SDK paths, and other machine-specific files are intentionally excluded from version control.

## About This Repository

These applications were created as course exercises, assignments, and experiments. They are kept together to show the progression of my Android development journey and to serve as a practical reference for future projects.

## Author

**Yunus Emre Kul**  
Android & Kotlin learner
