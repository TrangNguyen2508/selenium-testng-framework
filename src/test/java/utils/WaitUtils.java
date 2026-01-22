package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {
    private WebDriverWait wait;
    public WaitUtils(WebDriver driver){
        String timeoutStr = ConfigReader.get("timeout");
        int timeout = timeoutStr == null ? 10 : Integer.parseInt(timeoutStr);
        wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
    }
    public WebElement waitForVisible(By locator){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    public WebElement waitForClickable(By locator){
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
}
