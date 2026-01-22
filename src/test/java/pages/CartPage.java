package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class CartPage extends BasePage {
    public CartPage(WebDriver driver, WaitUtils waitUtils) {
        super(driver, waitUtils);
    }

    private By checkoutButton = By.id("checkout");

    public void clickCheckout() {
        click(checkoutButton, "Click Checkout button");
    }
}
