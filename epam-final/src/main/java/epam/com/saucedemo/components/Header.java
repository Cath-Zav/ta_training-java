package epam.com.saucedemo.components;

import epam.com.saucedemo.pages.BasePage;
import org.openqa.selenium.By;

public class Header extends BasePage {
    private static final By LOGO = By.className("app_logo");
    private static final By SHOPPING_CART = By.id("shopping_cart_container");
    private static final By BURGER_MENU = By.id("react-burger-menu-btn");

    public String getLogoText() {
        return getText(LOGO);
    }

    public boolean isCartDisplayed() {
        return isDisplayed(SHOPPING_CART);
    }

    public void openMenu() {
        click(BURGER_MENU);
    }
}
