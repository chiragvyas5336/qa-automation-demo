# QA Automation Demo — Chirag Vyas

Public portfolio demo of the automation frameworks I work with day to day:
**Playwright + TypeScript** for web and **Appium + Java** for mobile.

> **Important:** This repo contains only sample code written for demo purposes.
> It contains **no client or proprietary code** — no Solar Flow code, no
> company code, and no real app binaries.
>
> The sample suites here are small (a handful of tests each). They show the
> *style* of framework I build at work. They are **not** the 11,000+
> Playwright web cases or the 837 Appium mobile cases from my work on
> Solar Flow — those live in private company repos and are not shared here.

## What this shows

| Area | Tech | Sample |
| --- | --- | --- |
| Web automation | Playwright + TypeScript | Login, cart, checkout & sorting on SauceDemo |
| Mobile automation | Appium + Java + TestNG | Navigation & input flows on ApiDemos |
| CI | GitHub Actions | Playwright suite runs on every push |

## Folder structure

```
chirag-demo-automation/
├── README.md                      # this file
├── .gitignore
├── .github/workflows/playwright.yml   # CI: Playwright on push / PR
├── playwright-web-demo/           # Playwright + TypeScript
│   ├── package.json
│   ├── playwright.config.ts
│   ├── pages/                     # Page Objects
│   ├── tests/                     # login, cart, checkout, sorting
│   └── utils/
└── appium-mobile-demo/            # Appium + Java + TestNG
    ├── pom.xml
    ├── src/test/java/com/chirag/demo/
    │   ├── BaseTest.java
    │   ├── ApiDemosTest.java
    │   └── pages/
    ├── src/test/resources/testng.xml
    └── docs/appium-inspector-notes.md
```

## How to run — web (Playwright)

```bash
cd playwright-web-demo
npm install
npx playwright install chromium
npx playwright test
npx playwright show-report
```

Demo site: https://www.saucedemo.com (public demo store, `standard_user` / `secret_sauce`).

## How to run — mobile (Appium)

1. Start Appium server: `appium` (listening on http://127.0.0.1:4723)
2. Start an Android emulator (or connect a device) with the **ApiDemos**
   sample app installed (`io.appium.android.apis`). No app binary is
   included in this repo — install ApiDemos from the official Appium
   sample-app sources.
3. Run:

```bash
cd appium-mobile-demo
mvn test
```

Full steps, capabilities and Appium Inspector notes are in
[`appium-mobile-demo/README.md`](appium-mobile-demo/README.md).

## Tech stack

- **Web:** Playwright, TypeScript, Page Object Model
- **Mobile:** Appium 2, Java 17, TestNG, UiAutomator2
- **CI:** GitHub Actions (Ubuntu, Chromium)
- **AI-assisted:** ChatGPT / Claude / Cursor for test design and debugging
  — every result checked by hand

## Author

**Chirag Vyas** — Senior QA Analyst / QA Automation Engineer, Rajkot, India
- GitHub: https://github.com/chiragcrescenetek
- LinkedIn: https://linkedin.com/in/chirag-vyas-62518b76
