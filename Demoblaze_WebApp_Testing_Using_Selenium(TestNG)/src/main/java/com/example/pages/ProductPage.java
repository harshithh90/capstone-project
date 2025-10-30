package com.example.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductPage extends BasePage {

    @FindBy(xpath = "//div[@id='tbodyid']//h3[contains(@class, 'price-container')]")
    private WebElement priceElement;

    @FindBy(xpath = "//a[text()='Add to cart']")
    private WebElement addToCartButton;

    @FindBy(xpath = "//a[text()='Home ']")
    private WebElement homeLink;

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public double getPrice() {
        String txt = wait.until(ExpectedConditions.visibilityOf(priceElement)).getText();
        String digits = txt.replaceAll("[^0-9]", "");
        return Double.parseDouble(digits);
    }

    public void addToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
        // alert handling is done by caller
    }

    public void addToCartAndAcceptAlert() {
        addToCart();
        try {
            Alert a = wait.until(ExpectedConditions.alertIsPresent());
            a.accept();
        } catch (Exception e) {
            // ignore if no alert
        }
    }

    public void goHome() {
        wait.until(ExpectedConditions.elementToBeClickable(homeLink)).click();
    }
}
