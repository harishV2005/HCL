package com.hcl.q6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.*;

import java.nio.file.Paths;

public class DataDrivenLoginTest {

    private ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        driver.set(new ChromeDriver(options));
    }

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return new Object[][] {
            {"admin", "admin123", "Welcome"},
            {"user1", "wrongpass", "Invalid Credentials"},
            {"guest", "12345", "Invalid Credentials"}
        };
    }

    @Test(priority = 1, dataProvider = "loginData")
    public void testLoginWithMultipleDatasets(String username, String password, String expectedMsg) {
        String url = Paths.get("src/test/resources/banking_login.html").toAbsolutePath().toUri().toString();
        driver.get().get(url);

        driver.get().findElement(By.id("username")).sendKeys(username);
        driver.get().findElement(By.id("password")).sendKeys(password);
        driver.get().findElement(By.id("loginBtn")).click();

        String actualMsg = driver.get().findElement(By.id("msg")).getText();
        System.out.println("Tested [" + username + "/" + password + "] -> " + actualMsg);
        Assert.assertEquals(actualMsg, expectedMsg);
    }

    @Test(priority = 2, dependsOnMethods = "testLoginWithMultipleDatasets", invocationCount = 2)
    public void testPostLoginHealthCheck() {
        System.out.println("Post-login health check executed on thread: " + Thread.currentThread().getId());
        Assert.assertTrue(true);
    }

    @AfterMethod
    public void tearDown() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
