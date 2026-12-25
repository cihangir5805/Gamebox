# TurboX Android

Native Android Studio project. Open the repository root in Android Studio and allow Gradle sync.

## Version 0.3.0
- Compose dashboard: memory, battery temperature, thermal status, display refresh rate and SoC model where exposed
- Shizuku API/provider dependency and permission/binder status integration
- Distinguishes Shizuku ADB UID (2000) from root UID (0)
- Android sustained-performance request toggle (OEM support and effect vary)
- Manual before/after FPS comparison

## Not implemented yet
- Automatic in-game FPS capture
- Device-specific GPU telemetry
- Device-specific CPU/GPU tuning

TurboX does not write arbitrary values to kernel interfaces, overclock hardware, or disable thermal protections. Shizuku integration currently checks connection and permission only; it does not run privileged tuning commands. The sustained-performance API asks Android/OEM for a more consistent performance level and does not guarantee higher peak FPS.

Minimum Android: 8.0 (API 26). Target SDK: 35.
