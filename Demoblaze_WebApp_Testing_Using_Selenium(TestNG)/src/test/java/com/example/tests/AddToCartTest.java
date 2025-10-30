package com.example.tests;

import com.example.BaseDriver;
import com.example.config.Constants;
import com.example.pages.HomePage;
import com.example.pages.ProductPage;
import com.example.pages.CartPage;
import com.example.utils.ExcelUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.Step;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Epic("Shopping Cart Functionality")
@Feature("Add to Cart")
public class AddToCartTest {
    private static final Logger logger = LogManager.getLogger(AddToCartTest.class);
    private WebDriver driver;
    private HomePage home;

    @Step("Navigate to home page")
    private void navigateToHomePage() {
        home = new HomePage(driver);
        home.goToHome();
    }

    @Step("Verify home page title")
    private void verifyHomePageTitle() {
        Assert.assertTrue(driver.getTitle().contains("STORE"), "Home page not loaded correctly");
    }

    @BeforeMethod(alwaysRun = true)
    @Parameters({"browser"})
    public void setup(@Optional("chrome") String browser) {
        String b = (browser == null || browser.isEmpty()) ? Constants.DEFAULT_BROWSER : browser;
        driver = BaseDriver.getDriver(b);
    }

    @Test(description = "Add multiple products to cart and verify total (data-driven from CSV)")
    @Description("Test to add multiple products to cart and verify the total price")
    @Story("Multiple Products Cart Addition")
    @Severity(SeverityLevel.CRITICAL)
    public void addProductsToCart() throws Exception {
        navigateToHomePage();
        verifyHomePageTitle();

        List<Map<String, String>> products = ExcelUtils.loadData(Constants.PRODUCTS_DATA);
        List<String> productNames = new ArrayList<>();
        for (Map<String, String> r : products) productNames.add(r.get("productName"));

        double expectedTotal = 0.0;

        for (String productName : productNames) {
            logger.info("Opening product {}", productName);
            home.openProductByName(productName);
            ProductPage product = new ProductPage(driver);
            double price = product.getPrice();
            expectedTotal += price;
            product.addToCart();

            // handle alert
            try {
                Alert a = driver.switchTo().alert();
                a.accept();
            } catch (Exception e) {
                logger.warn("No alert after adding to cart: {}", e.getMessage());
            }
            product.goHome();
        }

        HomePage hp = new HomePage(driver);
        hp.goToCart();
        CartPage cart = new CartPage(driver);
        double actualTotal = cart.getCartTotal();

        Assert.assertEquals(actualTotal, expectedTotal, 0.01, "Cart total mismatch");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
