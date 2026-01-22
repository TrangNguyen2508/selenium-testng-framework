package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class CheckoutCompletePage extends BasePage {
    public CheckoutCompletePage(WebDriver driver, WaitUtils waitUtils) {
        super(driver, waitUtils);
    }

    private By successMessage = By.className("complete-header");

    public String getSuccessMessage() {
        return getText(successMessage);
    }
}
