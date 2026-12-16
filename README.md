# Android application testing — TP12

An Android Studio practical project with a Kotlin activity, XML layout and both local and instrumented test source sets, including an Espresso UI test.

## Repository contents

- `MainActivity.kt` — application activity.
- `activity_main.xml` — screen layout.
- `app/src/test/` — local unit tests.
- `app/src/androidTest/` — instrumented and Espresso tests.

## Technology stack

Kotlin, Android SDK, AndroidX Test, Espresso, Gradle

## Run locally

Open the project in Android Studio and run it on an emulator or device. Run local tests with `./gradlew test` and connected Android tests with `./gradlew connectedAndroidTest` (use `gradlew.bat` on Windows).

## Project notes

This README describes the repository's visible implementation and setup. Device-specific behaviour, external service configuration and runtime permissions should be verified in the target environment.

## Author

Aymen ELYAAKOUBI · [GitHub](https://github.com/Aymen-ELYAAKOUBI)
