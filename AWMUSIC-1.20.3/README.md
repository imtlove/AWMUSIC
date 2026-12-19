# AWMUSIC 1.20.3 — Android project

- Android application ID: `com.awmusic.player`
- Version: `1.20.3` (`versionCode` 1203)
- Minimum Android: 7.0 (API 24)
- Build: Kotlin + Jetpack Compose + Media3 dependencies
- Cloud build: GitHub Actions workflow at `.github/workflows/android.yml`

## Build an APK with GitHub Actions

1. Create a **private** GitHub repository named `AWMUSIC`.
2. Upload the contents of this project to the repository root (the `app`, `wear`, `build.gradle`, `settings.gradle`, and `.github` entries must be at the root).
3. Open the repository's **Actions** tab and enable Actions if prompted.
4. Run **AWMUSIC Android build** using **Run workflow**, or push to `main`/`master`.
5. When the workflow succeeds, open its run and download the `AWMUSIC-1.20.3-debug` artifact. Extract the ZIP to get the APK.

## Current implementation status — read before installing

This is a repaired, build-oriented development baseline, not a finished music service. The UI shell, onboarding choices, settings navigation, icon resources, app identity, and cloud build workflow are present. The following are **not yet implemented or verified**: real NetEase Cloud Music authentication/API server, actual catalog search and streaming, Media3 playback service/notification controls, offline downloads/cache management, complete translations, fully independent Apple Music-style and Material 3 screen implementations, and a functional Wear OS remote/player. The login screen intentionally does not collect passwords or send credentials to an unverified server.

A successful GitHub build only proves that the current source compiles; it does not mean the unfinished service features are ready. Do not enter NetEase credentials into third-party servers you do not trust.

## About

Developer: Aoicia  
Email: aoicia@outlook.com  
Version: 1.20.3
