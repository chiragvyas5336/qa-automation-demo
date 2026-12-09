/** Demo data for the public SauceDemo site — not real user data. */
export const USERS = {
  standard: { username: 'standard_user', password: 'secret_sauce' },
  lockedOut: { username: 'locked_out_user', password: 'secret_sauce' },
  wrongPassword: { username: 'standard_user', password: 'wrong_password' },
} as const;

export const CHECKOUT = {
  firstName: 'Chirag',
  lastName: 'Vyas',
  postalCode: '360001',
} as const;

export const PRODUCTS = {
  backpack: 'Sauce Labs Backpack',
  bikeLight: 'Sauce Labs Bike Light',
} as const;
