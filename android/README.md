# TurboX Android

Native Android Studio project. Open the repository root in Android Studio and allow Gradle sync.

## Current version: 0.2.0
- Compose dashboard
- Available memory, battery temperature, Android thermal status and display refresh-rate information
- Basic root-binary presence check (not proof of granted root)
- Manual before/after FPS comparison

## Not implemented yet
- Automatic in-game FPS capture
- Shizuku permission/session integration
- Root-authorized CPU/GPU tuning
- Device-specific frequency/thermal interface detection

CPU/GPU tuning must remain device-specific, reversible, and within manufacturer-supported limits. Do not write arbitrary values to sysfs or disable thermal protections. Validate on a test device before release.

Minimum Android: 8.0 (API 26). Target SDK: 35.
