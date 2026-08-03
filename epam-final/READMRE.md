# SauceDemo Layout Validation

Automated UI tests for SauceDemo application created as the final task for the EPAM Automated Testing module.

## Project Overview

The project verifies page layouts of the SauceDemo web application using Selenium WebDriver and the Page Object Model (POM).

Tested application:

https://www.saucedemo.com/

---

## Technology Stack

- Java 17
- Maven
- Selenium WebDriver 4
- JUnit 5
- WebDriverManager
- Log4j2
- Allure Report
- Page Object Model (POM)

---

## Project Structure

```
src
├── main
│   ├── components
│   ├── config
│   ├── driver
│   ├── pages
│   └── utils
│
└── test
    ├── listeners
    └── tests
```

---

## Test Scenarios

### UC-1 Login Page Layout

- Open Login page
- Verify Username field
- Verify Password field
- Verify Login button
- Verify "Swag Labs" logo

### UC-2 Inventory Page Layout

- Login as standard_user
- Verify redirect to Inventory page
- Verify:
    - Swag Labs logo
    - Shopping cart
    - Menu button
    - Sorting dropdown
    - Twitter, Facebook and LinkedIn links
- Verify sorting options
- Verify Burger menu items

### UC-3 Inventory Item Layout

- Login
- Open first inventory item
- Verify:
    - Product image
    - Product name
    - Product description
    - Product price
    - Add to cart button
    - Back to products button
    - Header
    - Footer

---

## Supported Browsers

- Chrome
- Firefox

Browser can be configured in:

```

src/main/resources/config.properties

```

Example:

```properties
browser=CHROME
```

or

```properties
browser=FIREFOX
```

---

## Running Tests

Run all tests:

```bash
mvn clean test
```

Run a single test:

```bash
mvn -Dtest=LoginLayoutTest test
```

---

## Allure Report

Generate report:

```bash
allure serve target/allure-results
```

or

```bash
allure generate target/allure-results --clean
allure open allure-report
```

---

## Design Pattern

The framework is based on:

- Page Object Model (POM)
- Component Object pattern
- Driver Manager
- ThreadLocal WebDriver
- Singleton-style driver management

---

## Logging

Logging is implemented using Log4j2.

---

# Original Task Description

## UC-1 Login Page Layout

Open Login page.

Verify the page contains:

- Username field
- Password field
- Login button
- Swag Labs text on the top.

## UC-2 Inventory Page Layout

Login with standard_user.

Verify user is redirected to the Inventory page.

Verify the page contains:

- Swag Labs text
- Cart icon
- Social networks links:
    - Twitter (X)
    - Facebook
    - LinkedIn
- Sorting dropdown

Verify sorting dropdown contains:

- Name (A to Z)
- Name (Z to A)
- Price (low to high)
- Price (high to low)

Verify the menu contains:

- All Items
- About
- Logout
- Reset App State

## UC-3 Inventory Item Page Layout

Login with standard_user.

Verify redirect to Inventory page.

Click on any inventory item.

Verify redirected to the item page.

Verify the page contains:

- Swag Labs text
- Product image
- Product name
- Product description
- Product price
- Add to cart button
- Back to products button
- Cart icon
- Menu button
- Twitter (X)
- Facebook
- LinkedIn

## Author

Kate Zavizion