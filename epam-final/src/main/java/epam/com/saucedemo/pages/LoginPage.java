package epam.com.saucedemo.pages;

import epam.com.saucedemo.config.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private static final By USERNAME_INPUT = By.id("user-name");
    private static final By PASSWORD_INPUT = By.id("password");
    private static final By LOGIN_BUTTON = By.id("login-button");
    private static final By LOGO = By.className("login_logo");

    private static final Logger logger = LogManager.getLogger(LoginPage.class);

    public boolean isUsernameDisplayed() {
        return isDisplayed(USERNAME_INPUT);
    }

    public boolean isPasswordDisplayed() {
        return isDisplayed(PASSWORD_INPUT);
    }

    public boolean isLoginButtonDisplayed() {
        return isDisplayed(LOGIN_BUTTON);
    }

    public String getLogoText() {
        return getText(LOGO);
    }

    public InventoryPage login(String username,
                               String password) {
        logger.info("Login as standard_user");
        type(USERNAME_INPUT, username);
        type(PASSWORD_INPUT, password);
        click(LOGIN_BUTTON);
        return new InventoryPage();
    }

    public InventoryPage login() {
        return login(
                ConfigReader.get("username"),
                ConfigReader.get("password"));
    }
}
