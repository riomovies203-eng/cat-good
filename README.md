# 🎄 CAT GOOD — Christmas Eve Release

> **⚠️ This is a beta.**
>
> CAT GOOD is currently in beta. **Check back on Christmas Eve, December 24, 2026, for the full version!** 🎁

# Cat Good (v1.0, releasing Dec 24)

A tiny OS-style shell app for BlackBerry 10's Android runtime (API 18), with built-in apps and gesture control.

## Gestures
- Swipe up from bottom: Home
- Swipe right from left edge: Back / Home
- Swipe down from top: Panel (swipe up to close)
- Double-tap: change theme
- Long-press on home: meow

## Build
Open in Android Studio, or run `gradle assembleRelease` (needs the Android SDK, platform 34). APK ends up in `app/build/outputs/apk/`.

## Install on BB10 (10.3.x)
Copy the APK to the phone and open it from the file manager, or run:

`blackberry-deploy -installApp -device <ip> -password <pw> CatGood.apk`

If the APK won't install, repackage with `bar-dex`/`blackberry-apkdeploy` from the BB10 Android tools.

## Download
Download `app-debug.apk` from the files listed in this GitHub repository.

## NOTICE
CAT GOOD is designed for BlackBerry 10 devices running OS 10.3 or later. Compatibility has not yet been confirmed on every device.
