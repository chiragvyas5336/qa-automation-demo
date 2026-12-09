import { test } from '@playwright/test';
import { LoginPage } from '../pages/LoginPage';
import { InventoryPage } from '../pages/InventoryPage';
import { CartPage } from '../pages/CartPage';
import { CheckoutPage } from '../pages/CheckoutPage';
import { CHECKOUT, PRODUCTS, USERS } from '../utils/test-data';

test('end-to-end purchase completes successfully', async ({ page }) => {
  const login = new LoginPage(page);
  await login.goto();
  await login.login(USERS.standard.username, USERS.standard.password);

  const inventory = new InventoryPage(page);
  await inventory.expectLoaded();
  await inventory.addToCart(PRODUCTS.backpack);
  await inventory.openCart();

  const cart = new CartPage(page);
  await cart.expectLoaded();
  await cart.expectItemPresent(PRODUCTS.backpack);
  await cart.proceedToCheckout();

  const checkout = new CheckoutPage(page);
  await checkout.fillDetails(CHECKOUT.firstName, CHECKOUT.lastName, CHECKOUT.postalCode);
  await checkout.finish();
  await checkout.expectOrderComplete();
});
