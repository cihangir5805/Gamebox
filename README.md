# TurboX

TurboX is an Android performance-helper project. The GitHub Pages site is the project overview; the native Android Studio app source is in the repository root and `app/`.

## Version 0.2.0
- Native Kotlin + Jetpack Compose Android app
- Available memory, battery temperature, thermal status and display refresh-rate information
- Basic root-binary presence check (not proof of granted root)
- Manual before/after FPS comparison

## Not implemented yet
- Automatic in-game FPS capture
- Shizuku permission/session integration
- Root-authorized CPU/GPU tuning
- Device-specific frequency/thermal interface detection

CPU/GPU tuning must remain device-specific, reversible, and within manufacturer-supported limits. TurboX does not write arbitrary values to kernel interfaces or disable thermal protections. No FPS gain is guaranteed.

## Build
Open the repository root in Android Studio, install Android SDK 35, sync Gradle, then run on a test device. This source update has not yet been built or tested on a physical phone.

## Website
GitHub Pages serves the root `index.html`.
