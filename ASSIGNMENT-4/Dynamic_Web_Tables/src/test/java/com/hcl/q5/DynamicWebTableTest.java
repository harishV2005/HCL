package com.hcl.q5;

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
import java.util.List;

public class DynamicWebTableTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        driver = new ChromeDriver(options);
    }

    @Test
    public void testDynamicTransactionTable() {
        String fileUrl = Paths.get("src/test/resources/transactions.html").toAbsolutePath().toUri().toString();
        driver.get(fileUrl);

        // 1. Identify total rows and columns dynamically
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='transactionsTable']/tbody/tr"));
        List<WebElement> cols = driver.findElements(By.xpath("//table[@id='transactionsTable']/thead/tr/th"));
        System.out.println("Total Rows: " + rows.size() + ", Total Columns: " + cols.size());

        // 2. XPath to identify row containing Customer ID C102
        WebElement rowC102 = driver.findElement(By.xpath("//table[@id='transactionsTable']/tbody/tr[td[1]='C102']"));
        String amountC102 = rowC102.findElement(By.xpath("./td[4]")).getText();
        String statusC102 = rowC102.findElement(By.xpath("./td[5]")).getText();

        System.out.println("Customer C102 -> Amount: " + amountC102 + ", Status: " + statusC102);
        Assert.assertEquals(amountC102, "3000");
        Assert.assertEquals(statusC102, "Pending");

        // 3. Validate whether Customer C101 transaction status is Success
        String statusC101 = driver.findElement(By.xpath("//table[@id='transactionsTable']/tbody/tr[td[1]='C101']/td[5]")).getText();
        Assert.assertEquals(statusC101, "Success", "C101 transaction should be Success");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
