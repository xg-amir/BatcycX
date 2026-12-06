# Cycle Count

A tiny, single-screen Android app written in Java. It displays only the battery cycle count supplied by Android. No internet permission, ads, analytics, background service, or third-party libraries.

## Compatibility
- Android 14 (API 34) or newer.
- The phone's battery/firmware must publish `android.os.extra.CYCLE_COUNT`. If it does not, the app displays `—`.
- It never estimates a cycle count.

## Build on a phone using GitHub Actions
1. Extract this ZIP.
2. Create a GitHub repository and upload the **contents** of the `CycleCount` folder (not the outer folder) to it. Make sure `.github/workflows/build.yml` is included.
3. Open the repository on GitHub, select **Actions**, then **Build Cycle Count APK**, then **Run workflow**.
4. Wait for the workflow to finish successfully. Open that run and download the `CycleCount-debug-apk` artifact.
5. Extract the artifact ZIP. Install `app-debug.apk` on your Android phone.

The APK is a debug build. Android may ask you to allow installs from the browser or file manager you used.

## Build on a computer
Open this folder in Android Studio with Android SDK Platform 35 installed, then select **Build > Build APK(s)**. The debug APK is generated under `app/build/outputs/apk/debug/`.
