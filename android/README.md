# TurboX Android

Native Android Studio project. Open the repository root in Android Studio and allow Gradle sync.

## Current version: 0.4.0
- Compose dashboard: memory, battery temperature, thermal status, refresh rate and SoC model
- Shizuku binder/permission status, distinguishing root UID 0 from ADB UID 2000
- Checks whether the device supports sustained performance mode before offering the toggle
- Best-effort read-only CPU/GPU frequency telemetry from common exposed sysfs paths
- Manual before/after FPS comparison

## Not implemented
- Automatic FPS capture inside third-party games (not exposed consistently to ordinary apps)
- CPU/GPU tuning or overclocking; requires verified vendor-specific supported controls

No arbitrary kernel writes and no disabling thermal protection. Shizuku currently handles connection/permission state only. Sustained mode is a consistency hint, not a peak-FPS boost guarantee.

Minimum Android: 8.0 (API 26). Target SDK: 35.
