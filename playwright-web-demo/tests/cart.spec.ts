import { test } from '@playwright/test';
import { LoginPage } from '../pages/LoginPage';
import { InventoryPage } from '../pages/InventoryPage';
import { CartPage } from '../pages/CartPage';
import { PRODUCTS, USERS } from '../utils/test-data';

test.describe('Cart', () => {
  test.beforeEach(async ({ page }) => {
    const login = new LoginPage(page);
    await login.goto();
    await login.login(USERS.standard.username, USERS.standard.password);
    await new InventoryPage(page).expectLoaded();
  });

  test('adding a product updates the cart badge and cart page', async ({ page }) => {
    const inventory = new InventoryPage(page);
    await inventory.addToCart(PRODUCTS.backpack);
    await inventory.expectCartCount(1);
    await inventory.openCart();

    const cart = new CartPage(page);
    await cart.expectLoaded();
    await cart.expectItemPresent(PRODUCTS.backpack);
  });

  test('adding two products then removing one leaves one item', async ({ page }) => {
    const inventory = new InventoryPage(page);
    await inventory.addToCart(PRODUCTS.backpack);
    await inventory.addToCart(PRODUCTS.bikeLight);
    await inventory.expectCartCount(2);
    await inventory.openCart();

    const cart = new CartPage(page);
    await cart.removeItem(PRODUCTS.bikeLight);
    await cart.expectItemPresent(PRODUCTS.backpack);
  });
});
