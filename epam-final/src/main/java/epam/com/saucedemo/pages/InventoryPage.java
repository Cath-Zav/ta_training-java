package epam.com.saucedemo.pages;

import epam.com.saucedemo.components.BurgerMenu;
import epam.com.saucedemo.components.Footer;
import epam.com.saucedemo.components.Header;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class InventoryPage extends BasePage {
    private final Header header = new Header();
    private final Footer footer = new Footer();
    private final BurgerMenu menu = new BurgerMenu();

    private static final By SORT_DROPDOWN = By.className("product_sort_container");
    private static final By SORT_OPTIONS = By.cssSelector(".product_sort_container option");
    private static final By INVENTORY_LINKS = By.cssSelector(".inventory_item_name");

    public Header header() {
        return header;
    }

    public Footer footer() {
        return footer;
    }

    public BurgerMenu menu() {
        return menu;
    }

    public boolean isSortingDisplayed() {
        return isDisplayed(SORT_DROPDOWN);
    }

    public List<String> getSortingOptions() {
        return findAll(SORT_OPTIONS)
                .stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());

    }

    public InventoryItemPage openFirstItem() {
        return openItem(0);
    }

    public InventoryItemPage openItem(int index) {
        findAll(INVENTORY_LINKS)
                .get(index)
                .click();
        return new InventoryItemPage();
    }
}
