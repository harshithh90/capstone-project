package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {

    @FindBy(id = "cartur")
    private WebElement cartLink;

    @FindBy(xpath = "//div[@id='tbodyid']")
    private WebElement productsContainer;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void goToHome() {
        driver.get(com.example.config.Constants.APP_URL);
    }

    public void openProductByName(String name) {
        wait.until(ExpectedConditions.elementToBeClickable(
                org.openqa.selenium.By.xpath("//a[normalize-space(text())='" + name + "']")))
                .click();
    }

    public void openFirstProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='tbodyid']//a[@class='hrefch']"))).click();
    }

    public void goToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();
    }
}
