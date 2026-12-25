# TurboX

TurboX is an Android performance-helper project. The GitHub Pages site is the project overview; the native Android Studio app source is in `app/`.

## Version 0.4.0
- Kotlin + Jetpack Compose Android app
- Device, memory, battery temperature, thermal and display refresh-rate information
- Shizuku binder/permission status with ADB UID vs root UID distinction
- Checks Android sustained-performance support before enabling its request
- Read-only best-effort CPU/GPU frequency telemetry from exposed sysfs nodes
- Manual FPS before/after comparison; no false in-game FPS readings

## Not implemented
- Automatic PUBG/third-party-game FPS capture (not generally exposed to ordinary apps)
- CPU/GPU frequency changes or overclocking; device-specific safe vendor interfaces are not yet established

TurboX does not write arbitrary kernel values or disable thermal protections. Sustained performance mode targets consistency, not guaranteed higher peak FPS. Shizuku currently checks connection/permission only.

## Build
Open the repository root in Android Studio, install Android SDK 35, sync Gradle, then run on a test device. GitHub Actions builds a debug APK artifact.

## Website
GitHub Pages serves the root `index.html`.
