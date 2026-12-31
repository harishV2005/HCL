package com.hcl.q7.tests;

import com.hcl.q7.pages.LoginPage;
import com.hcl.q7.pages.ProductPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Paths;

public class ECommerceOrderTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        driver = new ChromeDriver(options);
    }

    @Test
    public void testEndToEndOrderFlow() {
        String url = Paths.get("src/test/resources/ecommerce.html").toAbsolutePath().toUri().toString();
        driver.get(url);

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("customer01");

        ProductPage productPage = new ProductPage(driver);
        productPage.searchAndOrder("Laptop");

        String confirmation = productPage.getOrderConfirmation();
        System.out.println("POM E2E Output: " + confirmation);
        Assert.assertEquals(confirmation, "Order Confirmed: #ORD-2026");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
