package epam.com.saucedemo.pages;

import epam.com.saucedemo.config.ConfigReader;
import epam.com.saucedemo.driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public abstract class BasePage {

    protected WebElement find(By locator) {
        return waitUntilVisible(locator);
    }

    protected void click(By locator) {
        find(locator).click();
    }

    protected void type(By locator, String text) {
        WebElement element = find(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        return find(locator).getText();
    }

    protected boolean isDisplayed(By locator) {
        return find(locator).isDisplayed();
    }

    protected List<WebElement> findAll(By locator) {
        return DriverManager.getDriver().findElements(locator);
    }

    protected WebElement waitUntilVisible(By locator) {
        return new WebDriverWait(
                DriverManager.getDriver(),
                Duration.ofSeconds(Integer.parseInt(
                        ConfigReader.get("timeout"))))
                .until(
                        ExpectedConditions.visibilityOfElementLocated(locator));
    }
}
