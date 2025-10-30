package com.example.tests;

import com.example.BaseDriver;
import com.example.config.Constants;
import com.example.pages.HomePage;
import com.example.pages.ProductPage;
import com.example.pages.CartPage;
import com.example.pages.CheckoutPage;
import com.example.utils.ExcelUtils;
// logging removed from this test; page objects handle necessary waits and alerts
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

public class PlaceOrderTest {
    private WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    @Parameters({"browser"})
    public void setup(@Optional("chrome") String browser) {
        String b = (browser == null || browser.isEmpty()) ? Constants.DEFAULT_BROWSER : browser;
        driver = BaseDriver.getDriver(b);
    }

    @Test(description = "Place an order using Place Order modal, data-driven from users CSV")
    public void placeOrder() throws Exception {
        HomePage home = new HomePage(driver);
        home.goToHome();

        // open first product via page object
        home.openFirstProduct();
        ProductPage product = new ProductPage(driver);
        product.addToCartAndAcceptAlert();

        home.goToCart();
        CartPage cart = new CartPage(driver);
        // open checkout modal
        cart.placeOrder();

        List<Map<String, String>> users = ExcelUtils.loadData(Constants.USERS_DATA);
        Map<String, String> first = users.get(0);

    CheckoutPage checkout = new CheckoutPage(driver);
    checkout.fillOrder(first.get("name"), first.get("country"), first.get("city"), first.get("card"), first.get("month"), first.get("year"));
    // submit and handle either alert or modal
    checkout.confirmPurchase();

    // verify confirmation modal header text
    String header = checkout.getConfirmationHeader();
    org.testng.Assert.assertTrue(header != null && header.contains("Thank you"), "Confirmation header did not contain expected text. Actual: " + header);

    // close the confirmation dialog
    checkout.closeConfirmation();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
