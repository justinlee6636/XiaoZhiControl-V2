# XiaoZhi Control

**Android control app for the XiaoZhi AI robot dog (ESP32-C3)**

This project is designed so you can build a real, installable APK **entirely in the browser** using GitHub Actions — **no Android Studio required**.

---

## Features (current version)

| Feature | Status |
|---------|--------|
| AI Chat | Demo UI (ready for real firmware API) |
| Robot Controls (direction + actions) | Demo UI |
| Wi-Fi / Battery / Device status | Demo values |
| Settings (robot IP, preferences) | Working local settings |
| Responsive layout | Fits Redmi 17 5G and other phones |
| Safe areas / system insets | Respected (no overlap with status bar or nav bar) |
| Portrait only | Yes |

> **Important:** Real robot communication needs the correct XiaoZhi firmware / API endpoints. The app currently runs in **demo mode**.

---

## How to build the APK (browser only)

### 1. Create / open the GitHub repository

- Repository name: `XiaoZhiControl`
- Visibility: Public (recommended so Actions are free)
- Owner: `Justinlee6636`

### 2. Upload this project

**Easiest way (browser):**

1. Go to your empty repository on GitHub.
2. Click **“uploading an existing file”** (or the “Add file” → “Upload files” button).
3. Drag **all the files and folders** from this ZIP into the browser window  
   (or select the whole extracted folder).
4. Commit the files to the `main` branch.

**Alternative:** Use the GitHub web editor or any online Git tool.

### 3. Trigger the cloud build

1. Open the **Actions** tab of the repository.
2. Select the workflow **“Build Android APK”**.
3. Click **“Run workflow”** → **“Run workflow”**.
4. Wait 2–4 minutes for the build to finish (green checkmark).

### 4. Download the APK

1. Open the finished workflow run.
2. Scroll to the **Artifacts** section at the bottom.
3. Download **XiaoZhiControl-debug**.
4. Unzip the downloaded file — inside you will find `app-debug.apk`.

### 5. Install on your phone

1. Transfer `app-debug.apk` to your Redmi 17 5G (or any Android phone).
2. Open the file and allow installation from unknown sources if asked.
3. Launch **XiaoZhi Control**.

---

## Project structure

```
XiaoZhiControl/
├── .github/workflows/build.yml   ← GitHub Actions cloud build
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/.../MainActivity.kt + screens
│       └── res/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradle/wrapper/
├── gradlew / gradlew.bat
└── README.md
```

---

## Responsive UI notes

- Uses Jetpack Compose + Material 3.
- `enableEdgeToEdge()` + Scaffold `innerPadding` respect status bar and navigation bar.
- Content scrolls on smaller screens.
- Portrait orientation locked.
- Buttons and text scale with system font size.

Targeted for the **Redmi 17 5G** (6.9″, 720×1600) and adapts to other Android devices.

---

## Next steps (real robot)

1. Obtain the XiaoZhi ESP32-C3 firmware WebSocket / HTTP / MCP API documentation.
2. Replace the demo logic in `data/RobotState.kt` and the screens with real network calls (OkHttp is already included).
3. Add a connection service that keeps the link alive.

---

## License

This project is provided as a starting point for Justin’s XiaoZhi robot dog. Feel free to modify.
