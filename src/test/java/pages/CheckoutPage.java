package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class CheckoutPage extends BasePage {

    public CheckoutPage(WebDriver driver, WaitUtils waitUtils) {
        super(driver, waitUtils);
    }

    private By firstNameInput = By.id("first-name");
    private By lastNameInput = By.id("last-name");
    private By postalCodeInput = By.id("postal-code");
    private By continueButton = By.id("continue");

    public void fillInformation(String firstName, String lastName, String postalCode) {
        type(firstNameInput, firstName, "Enter first name: " + firstName);
        type(lastNameInput, lastName, "Enter last name: " + lastName);
        type(postalCodeInput, postalCode, "Enter postal code: " + postalCode);
    }

    public void clickContinue() {
        click(continueButton, "Click Continue button");
    }
}
