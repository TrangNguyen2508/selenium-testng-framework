package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class CheckoutOverviewPage extends BasePage {
    public CheckoutOverviewPage(WebDriver driver, WaitUtils waitUtils) {
        super(driver, waitUtils);
    }

    private By finishButton = By.id("finish");

    public void clickFinish() {
        click(finishButton, "Click Finish button");
    }
}
