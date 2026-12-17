# Android automation training

A small offline Android app for practicing UI test automation with Cursor. The
practice form validates a name and email, displays a result, and can be reset.
It does not send or store the entered data.

## Requirements

- JDK 17
- Android SDK Platform 35 and Android SDK Build Tools (install via Android Studio's SDK Manager)
- An Android emulator or device running API 23 or later for instrumented tests
- Cursor, or another editor with Android/Java support

Set `ANDROID_HOME` to your SDK directory, or set `sdk.dir` in an untracked
`local.properties` file. Open this repository in Cursor.

## Build and run

```sh
./gradlew assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
adb shell am start -n com.example.automationtraining/.MainActivity
```

On Windows, use `gradlew.bat` instead of `./gradlew`. Start an emulator or
connect a device with USB debugging enabled before installing the app.

## Run the example tests

With one emulator or device connected (`adb devices`), run:

```sh
./gradlew connectedDebugAndroidTest
```

The Espresso tests in `app/src/androidTest` cover missing name, invalid email,
successful submission, and reset. The HTML report is generated under
`app/build/reports/androidTests/connected/`.

## Practice with Cursor

1. Run the app and explore the form manually, including empty and invalid inputs.
2. Ask Cursor to explain the existing Espresso tests and how the stable resource
   IDs (`name_input`, `email_input`, `submit_button`, `reset_button`, and
   `result_text`) locate controls.
3. Add a test for whitespace-only names or for correcting an invalid email and
   resubmitting. Run the instrumented tests again and inspect the report.
4. Ask Cursor to review your test for independent setup and reliable assertions.
