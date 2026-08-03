package epam.com.saucedemo.tests;

import epam.com.saucedemo.pages.LoginPage;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("SauceDemo")
@Feature("Login")
public class LoginLayoutTest extends BaseTest {

    @Test
    @Story("Login page layout")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify Username, Password, Login button and Swag Labs logo.")
    void verifyLoginPageLayout() {

        LoginPage loginPage = new LoginPage();

        assertAll("Verify Login page layout",

                () -> assertEquals(
                        "Swag Labs",
                        loginPage.getLogoText(),
                        "Application logo text is incorrect"
                ),

                () -> assertTrue(
                        loginPage.isUsernameDisplayed(),
                        "Username field should be displayed"
                ),

                () -> assertTrue(
                        loginPage.isPasswordDisplayed(),
                        "Password field should be displayed"
                ),

                () -> assertTrue(
                        loginPage.isLoginButtonDisplayed(),
                        "Login button should be displayed"
                )
        );
    }
}