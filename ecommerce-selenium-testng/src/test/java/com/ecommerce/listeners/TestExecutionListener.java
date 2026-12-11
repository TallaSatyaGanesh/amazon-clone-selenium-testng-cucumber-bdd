package com.ecommerce.listeners;

import com.ecommerce.base.BaseTest;
import com.ecommerce.utils.ScreenshotUtil;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestExecutionListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("[LISTENER] Started: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("[LISTENER] PASSED: " + result.getName() +
                " (" + (result.getEndMillis() - result.getStartMillis()) + " ms)");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.err.println("[LISTENER] FAILED: " + result.getName() + " | Reason: " + result.getThrowable());
        Object testInstance = result.getInstance();
        if (testInstance instanceof BaseTest baseTest) {
            WebDriver driver = baseTest.getDriver();
            String savedPath = ScreenshotUtil.captureScreenshot(driver, result.getName());
            if (savedPath != null) {
                System.err.println("[LISTENER] Failure Screenshot saved at: " + savedPath);
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("[LISTENER] SKIPPED: " + result.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("[LISTENER] Suite Finished. Passed: " + context.getPassedTests().size() +
                ", Failed: " + context.getFailedTests().size());
    }
}
