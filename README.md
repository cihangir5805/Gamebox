# TurboX

TurboX is an Android performance-helper project. The GitHub Pages site is the project overview; the native Android app source is in `android/`.

## Current starter features
- Compose-based dark TurboX dashboard
- Available memory information
- Battery temperature (when Android exposes it)
- Android thermal status
- Screen refresh-rate information (not game FPS)

## Important limitations
- This starter does not overclock CPU/GPU, modify game files, inject graphics into games, or claim a guaranteed FPS increase.
- Third-party apps cannot read exact FPS for every game/device.
- Root and Shizuku are documented as future integration targets; this starter does not request either permission or run privileged commands.
- CPU performance controls must be added only where the device manufacturer exposes a supported interface.

## Open the Android app
Open the `android/` directory in Android Studio, install the Android SDK 35, sync Gradle, then run the app on a test device. Build and test on a spare/test device before everyday use.

## Website
GitHub Pages serves the root `index.html`.
