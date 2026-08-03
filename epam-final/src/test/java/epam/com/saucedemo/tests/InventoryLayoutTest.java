package epam.com.saucedemo.tests;

import epam.com.saucedemo.pages.InventoryPage;
import epam.com.saucedemo.pages.LoginPage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Epic("SauceDemo")
@Feature("Inventory")
public class InventoryLayoutTest extends BaseTest {

    @Test
    @DisplayName("Verify Inventory page layout")
    void verifyInventoryPageLayout() {

        InventoryPage inventoryPage = new LoginPage().login();

        assertAll("Inventory page",
                () -> assertEquals(
                        "Swag Labs",
                        inventoryPage.header().getLogoText()),
                () -> assertTrue(
                        inventoryPage.header().isCartDisplayed()),
                () -> assertTrue(
                        inventoryPage.header().isMenuButtonDisplayed()),
                () -> assertTrue(
                        inventoryPage.isSortingDisplayed()),
                () -> assertTrue(
                        inventoryPage.footer().isTwitterDisplayed()),
                () -> assertTrue(
                        inventoryPage.footer().isFacebookDisplayed()),
                () -> assertTrue(
                        inventoryPage.footer().isLinkedinDisplayed())
        );
    }

    @Test
    @DisplayName("Verify sorting options")
    void verifySortingOptions() {

        InventoryPage inventoryPage = new LoginPage().login();

        List<String> expectedOptions = List.of(
                "Name (A to Z)",
                "Name (Z to A)",
                "Price (low to high)",
                "Price (high to low)"
        );

        assertEquals(
                expectedOptions,
                inventoryPage.getSortingOptions()
        );
    }

    @Test
    @DisplayName("Verify burger menu items")
    void verifyBurgerMenuItems() {

        InventoryPage inventoryPage = new LoginPage().login();

        inventoryPage.header().openMenu();

        assertAll("Burger menu",

                () -> assertTrue(
                        inventoryPage.menu().isAllItemsDisplayed()),
                () -> assertTrue(
                        inventoryPage.menu().isAboutDisplayed()),
                () -> assertTrue(
                        inventoryPage.menu().isLogoutDisplayed()),
                () -> assertTrue(
                        inventoryPage.menu().isResetDisplayed())
        );
    }
}
