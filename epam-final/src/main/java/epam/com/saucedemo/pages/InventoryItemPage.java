package epam.com.saucedemo.pages;

import epam.com.saucedemo.components.Footer;
import epam.com.saucedemo.components.Header;
import org.openqa.selenium.By;

public class InventoryItemPage extends BasePage {

    private final Header header = new Header();
    private final Footer footer = new Footer();

    private static final By PRODUCT_IMAGE =
            By.className("inventory_details_img");

    private static final By PRODUCT_NAME =
            By.className("inventory_details_name");

    private static final By PRODUCT_DESCRIPTION =
            By.className("inventory_details_desc");

    private static final By PRODUCT_PRICE =
            By.className("inventory_details_price");

    private static final By ADD_TO_CART_BUTTON =
            By.id("add-to-cart");

    private static final By BACK_TO_PRODUCTS_BUTTON =
            By.id("back-to-products");

    public Header header() {
        return header;
    }

    public Footer footer() {
        return footer;
    }

    public boolean isProductImageDisplayed() {
        return isDisplayed(PRODUCT_IMAGE);
    }

    public boolean isProductNameDisplayed() {
        return isDisplayed(PRODUCT_NAME);
    }

    public boolean isProductDescriptionDisplayed() {
        return isDisplayed(PRODUCT_DESCRIPTION);
    }

    public boolean isProductPriceDisplayed() {
        return isDisplayed(PRODUCT_PRICE);
    }

    public boolean isAddToCartButtonDisplayed() {
        return isDisplayed(ADD_TO_CART_BUTTON);
    }

    public boolean isBackToProductsButtonDisplayed() {
        return isDisplayed(BACK_TO_PRODUCTS_BUTTON);
    }
}