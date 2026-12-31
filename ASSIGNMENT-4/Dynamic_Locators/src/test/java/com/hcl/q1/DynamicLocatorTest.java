package com.hcl.q1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Paths;

public class DynamicLocatorTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        driver = new ChromeDriver(options);
    }

    @Test
    public void testDynamicLoginButton() {
        String fileUrl = Paths.get("src/test/resources/login.html").toAbsolutePath().toUri().toString();
        driver.get(fileUrl);

        WebElement loginBtnXpath = driver.findElement(By.xpath("//button[starts-with(@id, 'login_btn_')]"));
        String dynamicId = loginBtnXpath.getAttribute("id");
        System.out.println("Located Login Button via Dynamic XPath. Current ID: " + dynamicId);

        WebElement loginBtnCss = driver.findElement(By.cssSelector("button[id^='login_btn_']"));
        loginBtnCss.click();

        String statusText = driver.findElement(By.id("status")).getText();
        System.out.println("Result after click: " + statusText);
        Assert.assertTrue(statusText.contains("Login Successful"), "Login should succeed");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
