package epam.com.saucedemo.components;

import epam.com.saucedemo.pages.BasePage;
import org.openqa.selenium.By;

public class BurgerMenu extends BasePage {
    private static final By ALL_ITEMS = By.id("inventory_sidebar_link");
    private static final By ABOUT = By.id("about_sidebar_link");
    private static final By LOGOUT = By.id("logout_sidebar_link");
    private static final By RESET = By.id("reset_sidebar_link");

    public boolean isAllItemsDisplayed() {
        return isDisplayed(ALL_ITEMS);
    }

    public boolean isAboutDisplayed() {
        return isDisplayed(ABOUT);
    }

    public boolean isLogoutDisplayed() {
        return isDisplayed(LOGOUT);
    }

    public boolean isResetDisplayed() {
        return isDisplayed(RESET);
    }
}
