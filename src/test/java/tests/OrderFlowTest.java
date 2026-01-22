package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class OrderFlowTest extends BaseTest {
    @Test (groups = {"regression"})
    public void userCanPlaceOrderSuccessfully(){
        //1. Login
        LoginPage loginPage = new LoginPage(driver, waitUtils);
        loginPage.login("standard_user", "secret_sauce");

        //2. Add product
        ProductsPage productsPage = new ProductsPage(driver, waitUtils);
        productsPage.addFirstProductToCart();
        productsPage.goToCart();

        //3. Cart > Checkout
        CartPage cartPage = new CartPage(driver, waitUtils);
        cartPage.clickCheckout();

        //4. Fill checkout info
        CheckoutPage checkoutPage = new CheckoutPage(driver, waitUtils);
        checkoutPage.fillInformation("Trang","Nguyen","1000");
        checkoutPage.clickContinue();

        //5. Overview -> Finish
        CheckoutOverviewPage overviewPage = new CheckoutOverviewPage(driver, waitUtils);
        overviewPage.clickFinish();

        //6. Verify success
        CheckoutCompletePage completePage = new CheckoutCompletePage(driver, waitUtils);
        String actualMessage = completePage.getSuccessMessage();

        Assert.assertEquals(actualMessage,"Thank you for your order!");
    }
}
