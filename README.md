# Cycle Count

A small Android app that displays the battery charge cycle count reported by the device.

## Features

- Displays battery cycle count
- Refreshes when the app is opened
- No ads or analytics
- No internet permission
- No background services
- No root required

## Requirements

- Android 14 or newer
- Device firmware must expose the battery cycle count

## How it works

The app reads `android.os.extra.CYCLE_COUNT` from Android's battery information broadcast.

If the device doesn't provide this value, the app displays `—`. It does not estimate or generate a cycle count.

## Build

The project uses Java and Gradle.

To build locally:

```bash
gradle assembleDebug
```

The APK will be generated at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

You can also build it using the GitHub Actions workflow included in this repository.

## Package

`com.amir.cyclecount`

## No License Free Open Source
