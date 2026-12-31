package com.hcl.q8;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FailureHandlingTest {

    private static final Logger logger = LogManager.getLogger(FailureHandlingTest.class);
    private WebDriver driver;

    public WebDriver getDriver() {
        return driver;
    }

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        driver = new ChromeDriver(options);
    }

    @Test
    public void testExceptionHandlingAndScreenshotCapture() {
        driver.get("data:text/html,<html><body><h1>Sample App</h1></body></html>");
        logger.info("Loaded sample page");

        try {
            driver.findElement(By.id("nonExistentElement")).click();
        } catch (NoSuchElementException e) {
            logger.warn("Caught expected NoSuchElementException: " + e.getMessage());
            String path = CustomTestListener.captureScreenshot(driver, "handled_failure");
            Assert.assertNotNull(path, "Screenshot should be captured on failure");
        }
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
