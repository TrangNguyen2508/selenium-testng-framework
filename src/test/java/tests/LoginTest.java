package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.CsvUtils;

public class LoginTest extends BaseTest {
    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return CsvUtils.readCsv("src/test/resources/testdata/login-data.csv");
    }
    @Test(dataProvider = "loginData", groups = {"smoke"})
    public void loginTest(String username, String password, String expected) {

        LoginPage loginPage = new LoginPage(driver,waitUtils);
        loginPage.login(username, password);

        if (expected.equals("success")) {
            Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
        } else {
            Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo.com"));
        }
    }

}
