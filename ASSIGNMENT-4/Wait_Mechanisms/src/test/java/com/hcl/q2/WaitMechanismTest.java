package com.hcl.q2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Paths;
import java.time.Duration;

public class WaitMechanismTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        driver = new ChromeDriver(options);
    }

    @Test
    public void testExplicitWaitForAccountBalance() {
        String fileUrl = Paths.get("src/test/resources/banking.html").toAbsolutePath().toUri().toString();
        driver.get(fileUrl);

        driver.findElement(By.id("loginBtn")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement balanceElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("account-balance")));

        String balanceText = balanceElement.getText();
        System.out.println("Retrieved after Explicit Wait: " + balanceText);
        Assert.assertEquals(balanceText, "Account Balance: $12,500.00");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
