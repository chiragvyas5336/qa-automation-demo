# Appium Inspector — locator notes

How the locators in this demo were found, so anyone can re-check them.

## Setup

1. Start Appium server: `appium`
2. Start the emulator with ApiDemos installed.
3. Open Appium Inspector and start a session with these capabilities:

```json
{
  "platformName": "Android",
  "appium:automationName": "UiAutomator2",
  "appium:deviceName": "Pixel_7_API_34",
  "appium:appPackage": "io.appium.android.apis",
  "appium:appActivity": ".ApiDemos"
}
```

## Locators used

| Screen / element | Strategy | Value | Notes |
| --- | --- | --- | --- |
| Home menu items (Views, Text, …) | `accessibility id` | e.g. `Views`, `Text` | The menu text is the content-desc — stable across builds |
| Views → Controls | `accessibility id` | `Controls` | After tapping Views, scroll if needed |
| Controls → Light Theme | `accessibility id` | `1. Light Theme` | Numbered list item |
| Text → LogTextBox | `accessibility id` | `LogTextBox` | Opens the text-input demo |
| LogTextBox input field | `class name` | `android.widget.EditText` | Only one EditText on that screen |

## Locator rules I follow

1. **Prefer accessibility id** — it is the most stable locator on Android.
2. **Avoid absolute XPath** — it breaks on the smallest layout change.
3. **Use explicit waits** (`WebDriverWait` + `ExpectedConditions`) instead of
   `Thread.sleep`, so tests wait only as long as needed.
4. **Re-inspect after an app update** — if a test fails with
   `NoSuchElementException`, open Inspector, find the new value, and update
   the Page Object — never hard-code a sleep to hide it.
