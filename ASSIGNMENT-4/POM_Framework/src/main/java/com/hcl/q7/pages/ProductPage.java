package com.hcl.q7.pages;

import com.hcl.q7.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {

    private final WebDriver driver;

    @FindBy(id = "searchBox")
    private WebElement searchBox;

    @FindBy(id = "searchBtn")
    private WebElement searchButton;

    @FindBy(id = "addToCartBtn")
    private WebElement addToCartButton;

    @FindBy(id = "payBtn")
    private WebElement payButton;

    @FindBy(id = "orderConfirmation")
    private WebElement orderConfirmationText;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void searchAndOrder(String product) {
        WaitUtils.waitForVisibility(driver, searchBox).sendKeys(product);
        searchButton.click();
        WaitUtils.waitForVisibility(driver, addToCartButton).click();
        WaitUtils.waitForVisibility(driver, payButton).click();
    }

    public String getOrderConfirmation() {
        return WaitUtils.waitForVisibility(driver, orderConfirmationText).getText();
    }
}
