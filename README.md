# Quick Tasks

A simple Android task list app built with Kotlin and Jetpack Compose.

**Repository:** https://github.com/discobanco/quick-tasks  
**Privacy policy:** https://discobanco.github.io/quick-tasks/privacy-policy.html

## Features

- Add tasks quickly from the home screen
- Mark tasks complete or incomplete
- Delete individual tasks
- Clear all completed tasks at once
- Tasks persist locally between app launches

## Requirements

- Android Studio
- JDK 17
- Android SDK 35

If Gradle can't find Java 17, set `org.gradle.java.home` in `gradle.properties` to your JDK path.

## Getting started

1. Clone this repository.
2. Open the project in Android Studio.
3. Let Gradle sync finish.
4. Run the `app` configuration on an emulator or device.

## Release build

1. Copy `keystore.properties.example` to `keystore.properties` and fill in your signing values.
2. Build a signed release bundle:

```bat
gradlew.bat bundleRelease
```

3. Upload `app/build/outputs/bundle/release/app-release.aab` to Google Play Console.

**Important:** Back up your release keystore and passwords. You need the same key for all future updates.

## GitHub Pages (privacy policy)

To enable the hosted privacy policy URL:

1. Open **Settings → Pages** in the GitHub repository.
2. Set **Source** to **Deploy from a branch**.
3. Choose branch **main**, folder **/docs**.
4. Save. The policy will be available at the URL above after a minute or two.

## Stack

- Kotlin
- Jetpack Compose + Material 3
- ViewModel
- DataStore Preferences
