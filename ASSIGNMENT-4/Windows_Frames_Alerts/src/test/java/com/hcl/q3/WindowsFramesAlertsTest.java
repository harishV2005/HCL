package com.hcl.q3;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Paths;
import java.util.Set;

public class WindowsFramesAlertsTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        driver = new ChromeDriver(options);
    }

    @Test
    public void testWindowsFramesAndAlerts() {
        String fileUrl = Paths.get("src/test/resources/insurance.html").toAbsolutePath().toUri().toString();
        driver.get(fileUrl);

        String parentWindow = driver.getWindowHandle();
        driver.findElement(By.id("policyDetailsBtn")).click();

        Set<String> allWindows = driver.getWindowHandles();
        for (String window : allWindows) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }

        driver.switchTo().frame("customerFrame");
        String customerInfo = driver.findElement(By.id("custInfo")).getText();
        System.out.println("Customer Info from Frame: " + customerInfo);
        Assert.assertTrue(customerInfo.contains("POL-9876"));

        driver.switchTo().defaultContent();

        driver.findElement(By.id("deletePolicyBtn")).click();
        Alert alert = driver.switchTo().alert();
        System.out.println("Alert Text: " + alert.getText());
        alert.accept();

        String status = driver.findElement(By.id("deleteStatus")).getText();
        System.out.println("Deletion Status: " + status);
        Assert.assertEquals(status, "Policy Deleted Successfully");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
