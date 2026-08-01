package epam.com.saucedemo.driver;

import org.openqa.selenium.WebDriver;

public final class DriveManager {
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    private DriveManager() {
    }

    public static void createDriver(Browser browser) {
        driver.set(DriverFactory.createDriver(browser));
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        driver.get().quit();
        driver.remove();
    }

}
