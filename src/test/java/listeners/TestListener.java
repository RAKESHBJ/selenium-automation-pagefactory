package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;


import org.apache.logging.log4j.Logger;

import utils.ScreenshotUtils;
import utils.ExtentReportManager;
import utils.LoggerUtils;

public class TestListener implements ITestListener {

    Logger log = LoggerUtils.getLogger(TestListener.class);

    private static ExtentReports extent = ExtentReportManager.getReport();

    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();


    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());

        test.set(extentTest);

        log.info("Test Started: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        test.get().pass("Test Passed");

        log.info("Test Passed: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {

        log.error("Test Failed: " + result.getName());

        test.get().fail(result.getThrowable());

        String path = ScreenshotUtils.captureScreenshot(result.getName());

        try {
            test.get().addScreenCaptureFromPath(path);
        } catch (Exception e) {
            log.error("Unable to attach screenshot to report", e);
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        test.get().skip("Test Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {

        extent.flush();

        log.info("Extent Report Generated");
    }
}