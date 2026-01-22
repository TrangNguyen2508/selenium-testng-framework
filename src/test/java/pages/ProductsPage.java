package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class ProductsPage extends BasePage {

    public ProductsPage(WebDriver driver, WaitUtils waitUtils) {
        super(driver, waitUtils);
    }

    private By addToCartButton = By.id("add-to-cart-sauce-labs-backpack");
    private By cartIcon = By.className("shopping_cart_link");

    public void addFirstProductToCart() {
        click(addToCartButton,"Add first product to cart");
    }

    public void goToCart() {
        click(cartIcon,"Go to cart");
    }
}
