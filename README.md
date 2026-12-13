# VAYRATH OS

A personal Android launcher and companion interface for the OnePlus 12R and Samsung Galaxy Tab A9+.

VAYRATH is an Android application—not a replacement firmware or custom ROM. It uses the Android HOME intent so it can be selected as the device's default launcher.

## VAYRATH Launcher 0.1

Initial foundation:
- Native Android launcher built with Kotlin and Jetpack Compose.
- Obsidian / graphite interface with restrained antique-gold accents.
- Live clock and date.
- App drawer with installed-app launching.
- Search/filter for installed apps.
- Responsive layouts for phones and tablets.
- GitHub Actions debug APK build.

## Build

Open this project in Android Studio and run the `app` configuration, or trigger the **Android CI** workflow. The workflow uploads a debug APK as a build artifact.

## Install

Install the generated APK, open Android Settings → Apps → Default apps → Home app, and select **VAYRATH**.

## Project direction

Later milestones: Chapter identity profiles, command centre, widgets, quick controls, and coordinated phone/tablet experiences.

## Technology

Kotlin · Jetpack Compose · Material 3 · Android Gradle Plugin
