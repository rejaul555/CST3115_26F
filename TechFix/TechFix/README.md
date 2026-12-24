# TechFix — Android field-service prototype

A starter Android Studio project using Kotlin, Jetpack Compose, MVVM-style ViewModel/repository separation, Room, Retrofit, WorkManager, Google Maps Compose, Fused Location Provider, and encrypted local preferences.

## Open and run

1. Extract `TechFix.zip` and open the `TechFix` folder in the latest Android Studio.
2. Let Gradle sync. Use JDK 17 for Android Gradle Plugin 8.13.2. The app's Java/Kotlin bytecode target is 11.
3. Create a Google Maps Platform API key with **Maps SDK for Android** enabled. Replace `YOUR_GOOGLE_MAPS_API_KEY` in `app/build.gradle.kts` (or configure a local secret before sharing the project).
4. Run on an emulator/device. Register a technician with a unique email and password of at least 8 characters, then sign in.
5. The first launch seeds three sample client tasks into Room. Use **Client map** for predefined markers and **My location** to request the device's current location.

## Architecture

- `data/`: Room entity, DAO, and database
- `network/`: Retrofit interface and remote DTO
- `repository/`: local task operations, network refresh, and prototype auth
- `worker/`: periodic task refresh worker (every 6 hours, network required)
- `MainActivity.kt`: Compose screens and ViewModel

## Important prototype notes

- **Authentication is local-only.** Registration data is stored in `EncryptedSharedPreferences`; the password is stored as a SHA-256 digest, not as plaintext. This is a classroom prototype, not production authentication. Production apps should use a backend, TLS, server-side password hashing (Argon2id/bcrypt/scrypt), authorization, and appropriate session/token handling. A local-only app cannot verify that a technician is actually authorized by the company.
- **Retrofit endpoint:** `TaskApi.kt` uses `https://example.com/api/` as a placeholder. Replace it with a reachable service that returns JSON matching `RemoteTask`. The app retains Room data when refresh fails.
- **Maps:** add a valid API key; map tiles will not load without it. Client coordinates and addresses are fictional demo data in Ottawa.
- **Location:** permission is requested at runtime and location is only read when the user taps the button. No background tracking is implemented.
- **Periodic updates:** Android WorkManager periodic work has a minimum interval of 15 minutes; this prototype runs every 6 hours and requires network connectivity.
- `EncryptedSharedPreferences` is a legacy/deprecated AndroidX Security Crypto API. It is included here to demonstrate encrypted local preferences for the assignment; for a production app, review the current Android security guidance and use an appropriate maintained credential/session approach.

## Main dependencies

AGP 8.13.2, Kotlin 2.2.20 + Compose compiler plugin, compile/target SDK 36, Room 2.8.3, Maps Compose 6.4.1, Play Services Location 21.3.0, WorkManager 2.10.5, Retrofit 2.11.0.
