package epam.com.saucedemo.components;

import epam.com.saucedemo.pages.BasePage;
import org.openqa.selenium.By;

public class Footer extends BasePage {
    private static final By TWITTER = By.cssSelector("[data-test='social-twitter']");
    private static final By FACEBOOK = By.cssSelector("[data-test='social-facebook']");
    private static final By LINKEDIN = By.cssSelector("[data-test='social-linkedin']");

    public boolean isTwitterDisplayed() {
        return isDisplayed(TWITTER);
    }

    public boolean isFacebookDisplayed() {
        return isDisplayed(FACEBOOK);
    }

    public boolean isLinkedinDisplayed() {
        return isDisplayed(LINKEDIN);
    }
}
