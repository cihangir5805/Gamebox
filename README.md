# TurboX

TurboX is an Android performance-helper project. The GitHub Pages site is the project overview; the native Android Studio app source is in `app/`.

## Version 0.3.0
- Kotlin + Jetpack Compose Android app
- Device, memory, battery temperature, thermal and refresh-rate information
- Shizuku API/provider integration for binder and permission status
- Distinguishes ADB-backed Shizuku from root-backed Shizuku
- Android sustained-performance request toggle
- Manual before/after FPS comparison

## Not implemented yet
- Automatic in-game FPS capture
- Device-specific GPU telemetry
- Device-specific CPU/GPU tuning

The app does not overclock hardware, write arbitrary kernel values or disable thermal protections. Shizuku currently checks connection and permission only. Sustained performance mode is an Android/OEM request, not a guaranteed FPS boost.

## Build
Open the repository root in Android Studio, install Android SDK 35, sync Gradle, then run on a test device. This source update has not yet been built or tested on a physical phone.

## Website
GitHub Pages serves the root `index.html`.
