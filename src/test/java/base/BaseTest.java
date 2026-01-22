package base;

import driver.DriverFactory;
import listeners.TestListener;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import utils.ConfigReader;
import utils.WaitUtils;

@Listeners(TestListener.class)
public class BaseTest {
    protected WebDriver driver;
    protected WaitUtils waitUtils;

    @BeforeMethod(alwaysRun = true)
    @Parameters("browser")
    public void setUp(@Optional String browserFromXml) {

        // Ưu tiên browser từ testng.xml, nếu không có thì lấy từ config.properties
        String browser = browserFromXml != null
                ? browserFromXml
                : ConfigReader.get("browser");

        DriverFactory.createDriver(browser);
        driver = DriverFactory.getDriver();
        waitUtils = new WaitUtils(driver);

        driver.get(ConfigReader.get("baseUrl"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
