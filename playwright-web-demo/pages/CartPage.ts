import { Page, Locator, expect } from '@playwright/test';

/** Cart page for saucedemo.com */
export class CartPage {
  readonly page: Page;
  readonly title: Locator;
  readonly checkoutButton: Locator;

  constructor(page: Page) {
    this.page = page;
    this.title = page.locator('.title');
    this.checkoutButton = page.locator('[data-test="checkout"]');
  }

  async expectLoaded() {
    await expect(this.title).toHaveText('Your Cart');
    await expect(this.page).toHaveURL(/cart\.html/);
  }

  async expectItemPresent(productName: string) {
    await expect(
      this.page.locator('.inventory_item_name', { hasText: productName }),
    ).toBeVisible();
  }

  async removeItem(productName: string) {
    const item = this.page.locator('.cart_item', { hasText: productName });
    await item.locator('button', { hasText: 'Remove' }).click();
  }

  async proceedToCheckout() {
    await this.checkoutButton.click();
  }
}
