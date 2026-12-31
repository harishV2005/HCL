package com.hcl.q10;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Paths;
import java.util.List;

public class SelfHealingFrameworkTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        driver = new ChromeDriver(options);
    }

    private WebElement findWithSelfHealing(By primaryLocator, List<By> fallbackLocators) {
        try {
            return driver.findElement(primaryLocator);
        } catch (NoSuchElementException e) {
            System.out.println("[Self-Healing] Primary locator failed: " + primaryLocator);
            for (By fallback : fallbackLocators) {
                List<WebElement> candidates = driver.findElements(fallback);
                if (!candidates.isEmpty()) {
                    System.out.println("[Self-Healing] Healed using fallback locator: " + fallback);
                    return candidates.get(0);
                }
            }
            throw e;
        }
    }

    @Test
    public void testSelfHealingCheckoutButton() {
        String url = Paths.get("src/test/resources/self_healing.html").toAbsolutePath().toUri().toString();
        driver.get(url);

        By primary = By.id("old_checkout_btn");
        List<By> aiFallbacks = List.of(
                By.cssSelector("[data-testid='checkout-action']"),
                By.xpath("//button[text()='Checkout']")
        );

        WebElement checkoutBtn = findWithSelfHealing(primary, aiFallbacks);
        checkoutBtn.click();

        String status = driver.findElement(By.id("checkoutStatus")).getText();
        System.out.println("Checkout Output: " + status);
        Assert.assertEquals(status, "Checkout Completed");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
