package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.TestLogger;
import utils.WaitUtils;

public class BasePage {

    protected WebDriver driver;
    protected WaitUtils waitUtils;

    public BasePage(WebDriver driver, WaitUtils waitUtils) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    // CLICK (có thể log hoặc không)
    public void click(By locator, String... stepDescription) {
        waitUtils.waitForClickable(locator).click();

        if (stepDescription.length > 0 && TestLogger.getTest() != null) {
            TestLogger.getTest().info(stepDescription[0]);
        }
    }

    // TYPE (có thể log hoặc không)
    public void type(By locator, String text, String... stepDescription) {
        WebElement element = waitUtils.waitForVisible(locator);
        element.clear();
        element.sendKeys(text);

        if (stepDescription.length > 0 && TestLogger.getTest() != null) {
            TestLogger.getTest().info(stepDescription[0]);
        }
    }

    public String getText(By locator) {
        return waitUtils.waitForVisible(locator).getText();
    }
}
