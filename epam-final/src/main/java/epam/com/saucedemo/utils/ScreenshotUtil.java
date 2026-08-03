package epam.com.saucedemo.utils;

import epam.com.saucedemo.driver.DriverManager;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public final class ScreenshotUtil {

    private ScreenshotUtil() {
    }

    @Attachment(value = "Screenshot", type = "image/png")
    public static byte[] takeScreenshot() {

        return ((TakesScreenshot) DriverManager.getDriver())
                .getScreenshotAs(OutputType.BYTES);

    }

}