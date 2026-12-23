# Profile Preferences

Persist and retrieve a user profile across activity restarts.

[Download debug APKs](https://github.com/YeshwanthRajSelvaraj/student-profile-android-app/releases/tag/debug-1) &middot; [Build instructions](#build-and-install) &middot; [End-to-end verification](#end-to-end-verification)

## End-to-End Architecture

SharedPreferences stores private key-value pairs on the device. It is designed for small settings and does not provide a credential vault.

```mermaid
flowchart TD
    A["Profile fields"] -->|User Input / Trigger| B["Input validation"]
    B -->|Validation & Processing| C["ProfilePrefs via SharedPreferences"]
    C -->|Persistence / System Output| D["Loaded profile and clear action"]
    classDef input fill:#dbeafe,stroke:#2563eb,color:#172554
    classDef core fill:#f1f5f9,stroke:#475569,color:#0f172a
    classDef result fill:#ccfbf1,stroke:#0f766e,color:#134e4a
    class A input
    class B,C core
    class D result
```

## Annotated UI Walkthrough

Each numbered red circle highlights the interactive component and its role in the end-to-end flow.
| Annotated Screen | Result State |
|---|---|
| ![SharedPreferencesApp annotated](docs/SharedPreferencesApp-annotated.png) | ![SharedPreferencesApp result](docs/SharedPreferencesApp-result.png) |

| Step | Component | Behavior |
|---|---|---|
| **1** | Profile Name | Captures the profile name stored in private SharedPreferences. |
| **2** | Profile ID | Captures the unique Profile ID key-value pair. |
| **3** | Save / Load / Clear | Persists, reloads, or clears profile data across activity restarts. |
| **4** | Persisted Output | Displays the loaded profile state retrieved from SharedPreferences. |


## Build and install

Use JDK 21, Android Studio and an Android SDK. Install the SDK platform listed below, accept its licenses and set ANDROID_HOME. Gradle downloads dependencies on the first build. No API key is required for the default build.

| Module | Application ID | Minimum API | Compile API | Source |
|---|---|---|---|---|
| app | `com.yesh.sharedpreferences` | 24 | 36.1 | [Java](app/src/main/java) |

```sh
git clone https://github.com/YeshwanthRajSelvaraj/student-profile-android-app.git
cd student-profile-android-app
./gradlew assembleDebug testDebugUnitTest
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

On Windows use `gradlew.bat` instead of `./gradlew`. Connect one test device or boot an emulator before running adb. Locally generated debug keys can differ from the release key. Uninstalling a mismatched build removes its local data.

## End-to-End Verification

Save Iris and Profile ID ID-404. Restart, tap Load and compare both fields. Clear and reload to check the empty state. Use synthetic profiles only.

### Verification Checklist

Record the Android API level, granted permissions, test inputs, expected result, and observed result. Repeat after restarting the activity to confirm state persistence. Distinguish a denied permission or unavailable sensor from a logic error. Gradle reports `NO-SOURCE` when a module has no unit tests.

Debug builds are provided for local testing and verification.
