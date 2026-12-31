package com.hcl.q4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Paths;
import java.time.Duration;

public class CollegeAdmissionTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        driver = new ChromeDriver(options);
    }

    @Test
    public void testCollegeRegistrationForm() {
        String formUrl = Paths.get("src/test/resources/admission.html").toAbsolutePath().toUri().toString();
        String certPath = Paths.get("src/test/resources/certificate.txt").toAbsolutePath().toString();

        driver.get(formUrl);

        // 1. Text Box
        driver.findElement(By.id("studentName")).sendKeys("Arun Kumar");

        // 2. Radio Button
        WebElement maleRadio = driver.findElement(By.id("male"));
        if (!maleRadio.isSelected()) {
            maleRadio.click();
        }

        // 3. Dropdown using Select class
        Select deptSelect = new Select(driver.findElement(By.id("department")));
        deptSelect.selectByVisibleText("Computer Science");

        // 4. Dynamically enabled Checkboxes
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement javaCheckbox = wait.until(ExpectedConditions.elementToBeClickable(By.id("skillJava")));
        if (javaCheckbox.isEnabled() && !javaCheckbox.isSelected()) {
            javaCheckbox.click();
        }

        // 5. File Upload
        driver.findElement(By.id("certificateUpload")).sendKeys(certPath);

        // 6. Submit Button & Validation
        driver.findElement(By.id("submitBtn")).click();
        String resultText = driver.findElement(By.id("result")).getText();
        System.out.println("Form Output: " + resultText);
        Assert.assertEquals(resultText, "Registration Submitted for Arun Kumar");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
