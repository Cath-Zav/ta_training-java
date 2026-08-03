package epam.com.saucedemo.tests;

import epam.com.saucedemo.pages.InventoryItemPage;
import epam.com.saucedemo.pages.InventoryPage;
import epam.com.saucedemo.pages.LoginPage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("SauceDemo")
@Feature("Inventory Item")
public class InventoryItemLayoutTest extends BaseTest {

    @Test
    @DisplayName("UC-3 Verify Inventory Item page layout")
    void verifyInventoryItemPageLayout() {

        InventoryPage inventoryPage = new LoginPage().login();

        InventoryItemPage itemPage = inventoryPage.openFirstItem();

        assertAll("Verify Inventory Item page layout",

                () -> assertEquals(
                        "Swag Labs",
                        itemPage.header().getLogoText(),
                        "Application logo text is incorrect"
                ),

                () -> assertTrue(
                        itemPage.header().isCartDisplayed(),
                        "Shopping cart should be displayed"
                ),

                () -> assertTrue(
                        itemPage.header().isMenuButtonDisplayed(),
                        "Menu button should be displayed"
                ),

                () -> assertTrue(
                        itemPage.isProductImageDisplayed(),
                        "Product image should be displayed"
                ),

                () -> assertTrue(
                        itemPage.isProductNameDisplayed(),
                        "Product name should be displayed"
                ),

                () -> assertTrue(
                        itemPage.isProductDescriptionDisplayed(),
                        "Product description should be displayed"
                ),

                () -> assertTrue(
                        itemPage.isProductPriceDisplayed(),
                        "Product price should be displayed"
                ),

                () -> assertTrue(
                        itemPage.isAddToCartButtonDisplayed(),
                        "Add to cart button should be displayed"
                ),

                () -> assertTrue(
                        itemPage.isBackToProductsButtonDisplayed(),
                        "Back to products button should be displayed"
                ),

                () -> assertTrue(
                        itemPage.footer().isTwitterDisplayed(),
                        "Twitter link should be displayed"
                ),

                () -> assertTrue(
                        itemPage.footer().isFacebookDisplayed(),
                        "Facebook link should be displayed"
                ),

                () -> assertTrue(
                        itemPage.footer().isLinkedinDisplayed(),
                        "LinkedIn link should be displayed"
                )

        );
    }
}
