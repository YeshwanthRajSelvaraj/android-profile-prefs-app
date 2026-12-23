# Student Preferences

Save and retrieve a student profile locally using SharedPreferences.

[Download debug builds](https://github.com/YeshwanthRajSelvaraj/android-shared-preferences/releases/latest) · Minimum Android API 24

## Build from source

Use JDK 21 and Android Studio with the Android SDK. Set ANDROID_HOME or open the project in Android Studio to configure the SDK. Install the platform requested by Gradle. The first build downloads dependencies.

\`\`\`sh
git clone https://github.com/YeshwanthRajSelvaraj/android-shared-preferences.git
cd android-shared-preferences
./gradlew assembleDebug testDebugUnitTest
\`\`\`

On Windows use \`gradlew.bat\` in place of \`./gradlew\`. Unit test tasks may report NO-SOURCE in modules without tests.

## Install and check

Connect one test device or start an emulator. With platform-tools on PATH, run

\`\`\`sh
adb install -r app/build/outputs/apk/debug/app-debug.apk
\`\`\`

Save a test profile, restart the app and load the record. Clear it and verify that the saved record is gone.

## Project layout

- [app](app/src/main) contains the manifest, code and resources for \`com.yesh.sharedpreferences\`.

Release APKs are debug builds for testing. Local builds use your own debug key. Switching signatures may require uninstalling the previous build, which clears local data.
