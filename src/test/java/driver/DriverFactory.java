// Create & return WebDriver (only 1 responsibility)
package driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class DriverFactory {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static void createDriver(String browser) {
        WebDriver driverInstance;

        switch (browser) {
            case "chrome":
                ChromeOptions optionsChrome = new ChromeOptions();
                optionsChrome.addArguments("--disable-notifications");
                optionsChrome.addArguments("--disable-infobars");
                optionsChrome.addArguments("--disable-save-password-bubble");
                optionsChrome.addArguments("--disable-features=PasswordLeakDetection");
                optionsChrome.addArguments("--guest");
                driverInstance = new ChromeDriver(optionsChrome);
                break;
            case "edge":
                EdgeOptions optionsEdge = new EdgeOptions();
                optionsEdge.addArguments("--disable-notifications");
                optionsEdge.addArguments("--disable-infobars");
                optionsEdge.addArguments("--disable-save-password-bubble");
                optionsEdge.addArguments("--disable-features=PasswordLeakDetection");
                optionsEdge.addArguments("--guest");
                System.setProperty(
                        "webdriver.edge.driver",
                        "D:\\WebDriver\\msedgedriver.exe"
                );
                driverInstance = new EdgeDriver(optionsEdge);
                break;
            default:
                throw new RuntimeException("Unsupported browser: " + browser);
        }
        driver.set(driverInstance);
    }

    public static WebDriver getDriver() {

        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}

