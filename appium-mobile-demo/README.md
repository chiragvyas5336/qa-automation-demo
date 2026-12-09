# Appium Mobile Demo — ApiDemos (Android)

Sample Appium + Java + TestNG framework against the public **ApiDemos**
sample app (`io.appium.android.apis`).

Demo only — no client or proprietary code, and **no app binary is
included** in this repo. You install ApiDemos yourself from the official
Appium sample-app sources (see Prerequisites).

## What it shows

- `BaseTest` — one place for driver setup/teardown with UiAutomator2
- `ApiDemosTest` — navigation, text input and list-scroll flows
- `pages/` — simple Page Objects with locators found via Appium Inspector
- `docs/appium-inspector-notes.md` — how each locator was found

## Prerequisites

1. **Java 17** and **Maven** (`java -version`, `mvn -version`)
2. **Appium 2** — `npm i -g appium` then `appium driver install uiautomator2`
3. **Android SDK / Android Studio** with an emulator (API 30+ recommended),
   or a real Android device with USB debugging on
4. **ApiDemos app installed** on the emulator/device — package
   `io.appium.android.apis`, launch activity `.ApiDemos`.
   Get it from the official Appium sample apps (github.com/appium/android-apidemos)
   — do not commit the APK here.

## How to run

```bash
# 1. Start the Appium server (default port 4723)
appium

# 2. In another terminal, start your emulator and check it is visible
adb devices

# 3. Run the tests
cd appium-mobile-demo
mvn test
```

If your emulator name differs, edit the `deviceName` in
`src/test/java/com/chirag/demo/BaseTest.java` (or pass
`-DdeviceName=Pixel_7_API_34` if you add that override — see the comment
in `BaseTest`).

## Structure

```
appium-mobile-demo/
├── pom.xml
├── src/test/java/com/chirag/demo/
│   ├── BaseTest.java        # driver setup/teardown, UiAutomator2 options
│   ├── ApiDemosTest.java    # sample tests
│   └── pages/
│       └── HomePage.java    # ApiDemos home screen
├── src/test/resources/testng.xml
└── docs/
    └── appium-inspector-notes.md
```

## Troubleshooting

- `Connection refused` on 4723 → Appium server is not running.
- `Activity never started` → ApiDemos is not installed, or the package /
  activity in `BaseTest` is wrong for your ApiDemos build.
- `NoSuchElementException` → the element locator changed in your ApiDemos
  version; re-inspect it with Appium Inspector (see `docs/`).
