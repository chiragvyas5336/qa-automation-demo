# Playwright Web Demo — SauceDemo

Sample Playwright + TypeScript framework using the **Page Object Model**,
against the public demo store https://www.saucedemo.com.

Demo only — no client or proprietary code. Login uses the site's own
public demo account: `standard_user` / `secret_sauce`.

## Run

```bash
npm install
npx playwright install chromium
npx playwright test          # headless
npx playwright test --ui     # UI mode
npx playwright show-report   # HTML report
```

## Structure

```
playwright-web-demo/
├── playwright.config.ts   # baseURL, Chromium, retries, HTML report, trace on retry
├── pages/
│   ├── LoginPage.ts       # login form
│   ├── InventoryPage.ts   # product list, sort, add to cart
│   ├── CartPage.ts        # cart contents, checkout button
│   └── CheckoutPage.ts    # checkout form, finish, confirmation
├── tests/
│   ├── login.spec.ts      # valid / invalid / locked-out login
│   ├── cart.spec.ts       # add to cart, badge count, remove
│   ├── checkout.spec.ts   # end-to-end purchase
│   └── sorting.spec.ts    # price low-to-high / high-to-low
└── utils/
    └── test-data.ts       # demo users and checkout data
```

## CI

GitHub Actions runs this suite on every push / PR that touches this
folder — see `../.github/workflows/playwright.yml`.
