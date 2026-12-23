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

