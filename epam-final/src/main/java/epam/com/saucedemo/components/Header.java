package epam.com.saucedemo.components;

import epam.com.saucedemo.pages.BasePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;

public class Header extends BasePage {
    private static final By LOGO = By.className("app_logo");
    private static final By SHOPPING_CART = By.id("shopping_cart_container");
    private static final By BURGER_MENU = By.id("react-burger-menu-btn");

    private static final Logger logger = LogManager.getLogger(Header.class);

    public String getLogoText() {
        return getText(LOGO);
    }

    public boolean isCartDisplayed() {
        return isDisplayed(SHOPPING_CART);
    }

    public boolean isMenuButtonDisplayed() {
        return isDisplayed(BURGER_MENU);
    }

    public void openMenu() {
        logger.info("Opening burger menu");
        click(BURGER_MENU);
    }
}
