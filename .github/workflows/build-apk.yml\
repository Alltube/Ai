# Ice Fishing AI (Android prototype)

This is a prototype project for an Android floating overlay and MediaProjection-based screen reader.

## Important limitations
- This prototype only OCR-reads visible text. It does **not** identify the wheel pointer position or reliably determine a completed round. Static labels on the game screen can be misread as results, so do not treat the current counts as verified game outcomes.
- It reports historical visible-label frequency only. It cannot predict hidden RNG outcomes or guarantee wins.
- Android requires the user to grant screen-capture permission for each capture session and the separate display-over-other-apps permission.
- The APK has not been compiled or device-tested in this environment.

## Build a debug APK
1. Upload this project folder to a GitHub repository.
2. Open the repository's **Actions** tab.
3. Run **Build Android APK** (or push to `main`).
4. Download the `IceFishingAI-debug-apk` artifact from the completed workflow. It contains `app-debug.apk`.

For local builds, use Android Studio with Android SDK platform 35 and Gradle 8.11.1, then run `assembleDebug`.


## Build an APK with GitHub Actions (no Android Studio required on your phone)

1. Create a GitHub account if you do not already have one.
2. On GitHub, create a **new empty repository** named `IceFishingAI`.
3. Extract this ZIP on a computer, then upload the *contents* of the `ice_fishing_ai` folder to the repository root (the `.github` folder must also be uploaded).
4. Open the repository's **Actions** tab. If GitHub asks, enable Actions.
5. Select **Build Android APK**, then choose **Run workflow**. A push to the `main` branch also starts a build.
6. When the run finishes successfully, open it and download the `IceFishingAI-debug-apk` artifact. Inside it is `app-debug.apk`.

The workflow builds a debug APK. It is not a Play Store release and has not been tested on a physical HONOR X9c. The current OCR prototype can mistake static labels for round outcomes; validate detections before relying on its statistics. It cannot predict a hidden RNG result.
