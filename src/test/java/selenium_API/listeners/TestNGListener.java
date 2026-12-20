package selenium_API.listeners;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.Status;
import Reports.ExtentManager;
import selenium_API.BasePages.WebDriverProvider;
import selenium_API.utilities.ScreenshotUtil;
import com.aventstack.extentreports.MediaEntityBuilder;


public class TestNGListener
        implements ITestListener, ISuiteListener {

    @Override
    public void onStart(ISuite suite) {

        ExtentManager.getInstance();

        System.out.println("Suite Started: "
                + suite.getName());
    }

    @Override
    public void onFinish(ISuite suite) {

        ExtentManager.flushReport();

        System.out.println("Suite Finished: "
                + suite.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {

        String testName =
                result.getMethod().getMethodName();

        String browser =
                result.getTestContext()
                .getCurrentXmlTest()
                .getParameter("browser");

        if (browser == null) {
            browser = "API / Not Applicable";
        }

        ExtentManager.createTest(
                testName + " - " + browser);

        ExtentManager.getTest().assignCategory(browser);

        ExtentManager.getTest().log(
                Status.INFO,
                "Thread ID: "
                + Thread.currentThread().getId());

        ExtentManager.getTest().log(
                Status.INFO,
                "Browser: " + browser);

        ExtentManager.getTest().log(
                Status.INFO,
                "Test Started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        ExtentManager.getTest().log(
                Status.PASS,
                "Test Passed: "
                + result.getMethod().getMethodName());

        ExtentManager.removeTest();
    }

    @Override
    public void onTestFailure(ITestResult result) {

        ExtentManager.getTest().log(
                Status.FAIL,
                "Test Failed: "
                + result.getMethod().getMethodName());

        ExtentManager.getTest().fail(
                result.getThrowable());

        Object instance = result.getInstance();

        if (instance instanceof WebDriverProvider) {

            WebDriver driver =
                    ((WebDriverProvider) instance).getDriver();

            if (driver != null) {

                String screenshot =
                        ScreenshotUtil.captureScreenshot(
                                driver,
                                result.getMethod().getMethodName());

                if (screenshot != null) {

                    try {

                        ExtentManager.getTest().fail(
                                "Failure Screenshot",
                                MediaEntityBuilder
                                .createScreenCaptureFromPath(
                                        screenshot)
                                .build());

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        ExtentManager.removeTest();
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        ExtentManager.getTest().log(
                Status.SKIP,
                "Test Skipped: "
                + result.getMethod().getMethodName());

        if (result.getThrowable() != null) {
            ExtentManager.getTest().skip(
                    result.getThrowable());
        }

        ExtentManager.removeTest();
    }
}