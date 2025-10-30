package com.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.By;

public class CheckoutPage extends BasePage {

    @FindBy(id = "name")
    private WebElement nameInput;

    @FindBy(id = "country")
    private WebElement countryInput;

    @FindBy(id = "city")
    private WebElement cityInput;

    @FindBy(id = "card")
    private WebElement cardInput;

    @FindBy(id = "month")
    private WebElement monthInput;

    @FindBy(id = "year")
    private WebElement yearInput;

    @FindBy(xpath = "//button[text()='Purchase']")
    private WebElement purchaseButton;

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void fillOrder(String name, String country, String city, String card, String month, String year) {
        wait.until(ExpectedConditions.visibilityOf(nameInput)).sendKeys(name);
        countryInput.sendKeys(country);
        cityInput.sendKeys(city);
        cardInput.sendKeys(card);
        monthInput.sendKeys(month);
        yearInput.sendKeys(year);
    }

    public void purchase() {
        wait.until(ExpectedConditions.elementToBeClickable(purchaseButton)).click();
    }

    public boolean isModalPresent() {
        return driver.findElements(By.xpath("//div[contains(@class,'modal-content')]")).size() > 0;
    }

    public void confirmPurchase() {
        purchase();
        try {
            org.openqa.selenium.Alert a = wait.until(ExpectedConditions.alertIsPresent());
            a.accept();
        } catch (Exception e) {
            // no alert, ignore
        }
    }

    /**
     * Returns the header text of the confirmation modal (e.g. "Thank you for your purchase!")
     */
    public String getConfirmationHeader() {
        try {
            org.openqa.selenium.WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    org.openqa.selenium.By.cssSelector(".sweet-alert h2, .sa-confirmation h2, .sa-success h2")));
            return header.getText();
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Closes the confirmation modal by clicking the OK/Confirm button.
     */
    public void closeConfirmation() {
        try {
            org.openqa.selenium.WebElement ok = wait.until(ExpectedConditions.elementToBeClickable(
                    org.openqa.selenium.By.cssSelector(".sweet-alert .confirm, .sa-button-container .confirm, button.confirm")));
            ok.click();
        } catch (Exception e) {
            // ignore if not present
        }
    }
}
