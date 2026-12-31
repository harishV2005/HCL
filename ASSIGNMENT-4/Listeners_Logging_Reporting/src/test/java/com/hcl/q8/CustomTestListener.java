package com.hcl.q8;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CustomTestListener implements ITestListener, ISuiteListener {

    private static final Logger logger = LogManager.getLogger(CustomTestListener.class);

    @Override
    public void onStart(ISuite suite) {
        logger.info("Suite Started: " + suite.getName());
    }

    @Override
    public void onFinish(ISuite suite) {
        logger.info("Suite Finished: " + suite.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        logger.info("TEST PASSED: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        logger.error("TEST FAILED: " + result.getName() + " | Reason: " + result.getThrowable().getMessage());
        Object instance = result.getInstance();
        if (instance instanceof FailureHandlingTest testInstance) {
            captureScreenshot(testInstance.getDriver(), result.getName() + "_" + timestamp);
        }
    }

    public static String captureScreenshot(WebDriver driver, String fileName) {
        if (driver == null) return null;
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File dest = new File("target/screenshots/" + fileName + ".png");
        try {
            FileUtils.copyFile(src, dest);
            logger.info("Screenshot saved at: " + dest.getAbsolutePath());
            return dest.getAbsolutePath();
        } catch (IOException e) {
            logger.error("Failed to save screenshot", e);
            return null;
        }
    }
}
