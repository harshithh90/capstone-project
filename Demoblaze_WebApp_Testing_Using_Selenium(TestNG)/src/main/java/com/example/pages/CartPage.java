package com.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class CartPage extends BasePage {

    @FindBy(xpath = "//tr/td[3]")
    private List<WebElement> priceCells;

    @FindBy(xpath = "//button[text()='Place Order']")
    private WebElement placeOrderButton;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public double getCartTotal() {
        wait.until(ExpectedConditions.visibilityOfAllElements(priceCells));
        double total = 0.0;
        for (WebElement p : priceCells) {
            total += Double.parseDouble(p.getText());
        }
        return total;
    }

    public void placeOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(placeOrderButton)).click();
    }
}
