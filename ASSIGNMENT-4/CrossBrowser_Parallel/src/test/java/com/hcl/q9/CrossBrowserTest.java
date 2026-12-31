package com.hcl.q9;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.Assert;
import org.testng.annotations.*;

public class CrossBrowserTest {

    private final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    @Parameters("browser")
    @BeforeMethod
    public void setUp(@Optional("chrome") String browser) {
        switch (browser.toLowerCase()) {
            case "firefox" -> {
                FirefoxOptions ffOptions = new FirefoxOptions();
                ffOptions.addArguments("--headless");
                driver.set(new FirefoxDriver(ffOptions));
            }
            case "edge" -> {
                EdgeOptions edgeOptions = new EdgeOptions();
                edgeOptions.addArguments("--headless=new");
                driver.set(new EdgeDriver(edgeOptions));
            }
            default -> {
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--headless=new");
                driver.set(new ChromeDriver(chromeOptions));
            }
        }
    }

    @Parameters("browser")
    @Test
    public void testEmployeePortalTitle(@Optional("chrome") String browser) {
        driver.get().get("data:text/html,<html><head><title>Employee Management</title></head><body><h1>Portal</h1></body></html>");
        String title = driver.get().getTitle();
        System.out.println("Browser: " + browser + " | Thread: " + Thread.currentThread().getId() + " | Title: " + title);
        Assert.assertEquals(title, "Employee Management");
    }

    @AfterMethod
    public void tearDown() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
