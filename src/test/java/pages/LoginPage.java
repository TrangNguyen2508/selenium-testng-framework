package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver, WaitUtils waitUtils) {
        super(driver, waitUtils);
    }
    private By usernameInput = By.id("user-name");
    private By passwordInput = By.id("password");
    private By loginButton = By.id("login-button");

    public void login(String username, String password){
        type(usernameInput,username,"Enter username: " + username);
        type(passwordInput,password, "Enter password: " + password);
        click(loginButton, "Click Login button");
    }
}
