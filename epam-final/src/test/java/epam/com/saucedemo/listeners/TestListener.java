package epam.com.saucedemo.listeners;

import epam.com.saucedemo.utils.ScreenshotUtil;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;

public class TestListener implements TestWatcher {

    @Override
    public void testFailed(
            ExtensionContext context,
            Throwable cause) {

        ScreenshotUtil.takeScreenshot();
    }
}
