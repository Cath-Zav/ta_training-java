package epam.com.saucedemo.tests;

import org.junit.jupiter.api.Test;

import java.sql.DriverManager;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LoginLayoutTest {
    class SmokeTest extends BaseTest {

        @Test
        void openSite() {
            assertEquals(
                    "Swag Labs",
                    DriverManager.getDriver().getTitle()
            );

        }

    }
}
