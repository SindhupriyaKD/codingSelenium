package Selenium.Screenshot;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;

import java.time.Duration;

public class TestListener extends BaseTest
{

    @AfterMethod
    public void captureResult(ITestResult result) {

        if (result.getStatus() == ITestResult.FAILURE) {
            String path = ScreenshotUtil.captureScreenshot(driver, result.getName());

            test.fail("Test Failed")
                    .addScreenCaptureFromPath(path);
        }
        else if (result.getStatus() == ITestResult.SUCCESS) {
            test.pass("Test Passed");
        }

        driver.quit();
    }
}