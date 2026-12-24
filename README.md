# Profile Preferences

Persist and retrieve a user profile across activity restarts.

[Download debug APKs](https://github.com/YeshwanthRajSelvaraj/android-profile-prefs-app/releases/tag/debug-1) &middot; [Architecture](#end-to-end-architecture) &middot; [Tech stack](#tech-stack) &middot; [Build and install](#build-and-install)

## End-to-End Architecture

SharedPreferences stores private key-value pairs on the device. It is designed for small settings and does not provide a credential vault.

```mermaid
flowchart LR
    subgraph UI["Presentation Layer"]
        Form["Name & Profile ID Fields"]
        Disp["Loaded Profile View"]
    end
    subgraph Store["Key-Value Persistence"]
        MA["Input Validation"]
        SP["SharedPreferences (ProfilePrefs)"]
    end
    Form --> MA -->|apply()| SP -->|getString()| Disp
```

## Tech Stack

| Layer | Technology |
|---|---|
| **Language** | Java 21 |
| **UI Framework** | XML + Material Components |
| **Core APIs & Libraries** | SharedPreferences Key-Value Store, Input Validation, Lifecycle State Restoration |
| **Build System** | Gradle Kotlin DSL + JDK 21 |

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


## Build and Install

Use **JDK 21**, Android Studio, and an Android SDK with the target platform installed. Gradle downloads dependencies automatically on the first build, and no API key is required for the default build.

| Module | Application ID | Minimum API | Compile API | Source |
|---|---|---|---|---|
| `app` | `com.yesh.sharedpreferences` | 24 | 36.1 | [Java](app/src/main/java) |

```sh
git clone https://github.com/YeshwanthRajSelvaraj/android-profile-prefs-app.git
cd android-profile-prefs-app
./gradlew assembleDebug testDebugUnitTest
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

On Windows, use `gradlew.bat` instead of `./gradlew`. Connect a physical device or boot an emulator before running `adb`.

## End-to-End Verification

Save Iris and Profile ID ID-404. Restart, tap Load and compare both fields. Clear and reload to check the empty state. Use synthetic profiles only.

### Verification Checklist

- Record the Android API level, granted runtime permissions, test inputs, expected outcome, and observed behavior.
- Restart the activity or process to confirm state persistence where applicable.
- Distinguish denied permissions or unavailable emulator sensors from application logic errors.

Debug builds are provided for local testing and verification.

---

If you find this project useful, please consider giving it a ⭐ star!
