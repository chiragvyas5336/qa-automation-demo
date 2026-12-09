import { test, expect } from '@playwright/test';
import { LoginPage } from '../pages/LoginPage';
import { InventoryPage } from '../pages/InventoryPage';
import { USERS } from '../utils/test-data';

test.describe('Login — saucedemo.com', () => {
  test('valid user can log in and see Products', async ({ page }) => {
    const login = new LoginPage(page);
    await login.goto();
    await login.login(USERS.standard.username, USERS.standard.password);
    await new InventoryPage(page).expectLoaded();
  });

  test('wrong password shows an error', async ({ page }) => {
    const login = new LoginPage(page);
    await login.goto();
    await login.login(USERS.wrongPassword.username, USERS.wrongPassword.password);
    await login.expectErrorContaining('Username and password do not match');
  });

  test('locked-out user cannot log in', async ({ page }) => {
    const login = new LoginPage(page);
    await login.goto();
    await login.login(USERS.lockedOut.username, USERS.lockedOut.password);
    await login.expectErrorContaining('Sorry, this user has been locked out');
    await expect(page).not.toHaveURL(/inventory\.html/);
  });
});
