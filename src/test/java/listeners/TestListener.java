package listeners;

import base.BaseTest;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import driver.DriverFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ExtentManager;
import utils.TestLogger;

import java.io.File;
import java.nio.file.Files;

public class TestListener implements ITestListener {

    private ExtentReports extent = ExtentManager.getExtent();
    private ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getName());
        TestLogger.setTest(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.fail("Test failed: " + result.getThrowable());

        WebDriver driver = null;


        if (result.getInstance() instanceof BaseTest) {
            driver = DriverFactory.getDriver();
        }

        if (driver == null) {
            System.out.println("Driver is null, cannot capture screenshot");
            return;
        }

        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            File screenshotDir = new File("reports/screenshots");
            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
            }

            File dest = new File(screenshotDir, result.getName() + ".png");
            Files.copy(src.toPath(), dest.toPath());

            test.addScreenCaptureFromPath("screenshots/" + result.getName() + ".png");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onFinish(org.testng.ITestContext context) {
        extent.flush();
    }
}
