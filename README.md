# Brainy Fools

Brainy Fools is an Android application for reporting dustbin-related issues. It provides a camera-based capture screen, a complaint form that can be shared by email or SMS, and a Google Maps screen for truck/location information.

## Features

- 3-second animated-style splash/welcome screen
- Camera capture with captured images displayed in the app
- Navigation drawer with separate capture, complaint, and map sections
- Complaint form with:
  - Complaint description
  - Dustbin number
  - Area details
  - 5-star rating
- Send complaint details through an email or SMS app
- Google Maps integration
- Runtime camera and storage permission requests on Android 6.0 and above
- Double-back press handling to exit the home screen

## Screens

| Screen | Description |
| --- | --- |
| Welcome | Splash screen shown for three seconds at launch |
| Capture | Opens the device camera and displays the captured photo |
| Complaint | Collects dustbin issue details and offers email/SMS actions |
| Truck Location | Displays a Google Maps view |

## Technology Stack

- Java
- Android SDK
- Android Support Library
- AndroidX-independent legacy Support and Design APIs
- Google Maps SDK for Android
- `com.github.clans:fab` floating action buttons
- Gradle

## Project Configuration

- Application ID: `com.example.brainyfools`
- Minimum SDK: 15 (Android 4.0.3)
- Target SDK: 28 (Android 9)
- Compile SDK: 28
- Version: `1.0` (`versionCode 1`)
- Gradle: 4.10.1
- Android Gradle Plugin: 3.3.2

## Requirements

- Android Studio compatible with Android Gradle Plugin 3.3.2
- Android SDK Platform 28
- Android SDK Build Tools
- JDK 8
- Google Play Services enabled on the test device or emulator
- A Google Maps Android API key

> This is a legacy Gradle project. Using a modern JDK or Gradle distribution without the matching Android Gradle Plugin configuration may cause build compatibility errors.

## Setup

1. Clone the repository:

   ```bash
   git clone https://github.com/ssingh465/SIH_Project.git
   cd SIH_Project
   ```

2. Open the project in Android Studio.

3. Ensure Android SDK Platform 28 is installed through the SDK Manager.

4. Create or select a Google Maps Android API key in the Google Cloud Console.

5. Enable the **Maps SDK for Android** for the project.

6. Add the key to the relevant build resource:

   - Debug: `app/src/debug/res/values/google_maps_api.xml`
   - Release: `app/src/release/res/values/google_maps_api.xml`

   Replace `YOUR_KEY_HERE` with the key:

   ```xml
   <string name="google_maps_key" templateMergeStrategy="preserve"
       translatable="false">YOUR_ACTUAL_API_KEY</string>
   ```

   Restrict the key to the Android package `com.example.brainyfools` and the correct SHA-1 signing certificate.

7. Build and run the app on an emulator or physical device.

## Build and Run

On macOS or Linux:

```bash
./gradlew assembleDebug
./gradlew installDebug
```

Or install and run the app through Android Studio.

On Windows:

```bat
gradlew.bat assembleDebug
gradlew.bat installDebug
```

The debug APK is generated at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Tests

Run local unit tests:

```bash
./gradlew test
```

Run connected instrumented tests with an emulator or device:

```bash
./gradlew connectedAndroidTest
```

The project currently includes the generated JUnit and Espresso example tests.

## Project Structure

```text
app/src/main/
├── java/com/example/brainyfools/
│   ├── WelcomeActivity.java
│   ├── HomeActivity.java
│   ├── ComplaintActivity.java
│   └── MapsActivity.java
├── res/
│   ├── layout/       # Activity and navigation layouts
│   ├── menu/         # Navigation drawer and app bar menus
│   ├── drawable/     # Icons and splash/image resources
│   ├── mipmap/       # Launcher icons
│   └── xml/          # FileProvider configuration
└── AndroidManifest.xml
```

## Permissions

The app requests:

- `CAMERA`
- `WRITE_EXTERNAL_STORAGE`
- `ACCESS_FINE_LOCATION`

Captured photos are stored in the device's public Pictures directory and exposed to the app through `FileProvider`.

## Current Configuration Notes

- Complaint email uses `complaints@example.com` in `app/src/main/res/values/strings.xml`; replace it with the intended public support address.
- SMS complaints use `+10000000000` in `app/src/main/res/values/strings.xml`; replace it with the intended public support number.
- Complaint submission depends on an email or SMS application installed on the device.
- The map currently uses a default Sydney marker and does not track the user's live location or real collection-truck locations.
- The Share and Rate drawer actions are UI placeholders.
- The app is not connected to an authentication service or backend database.
- The old Android Support Library is used instead of AndroidX.

## Package

The Android package name is:

```text
com.example.brainyfools
```
