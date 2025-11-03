package com.ecommerce.tests;

import com.ecommerce.base.BaseTest;
import com.ecommerce.pages.CartPage;
import com.ecommerce.pages.CheckoutPage;
import com.ecommerce.pages.HomePage;
import com.ecommerce.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {
    private LoginPage loginPage;
    private HomePage homePage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    @BeforeMethod
    public void setupTest() {
        loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        homePage = new HomePage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);
    }

    @Test(priority = 1)
    public void testCheckoutProcess() {
        // Add product to cart
        String productName = "Sauce Labs Backpack";
        homePage.addProductToCart(productName);
        homePage.goToCart();
        
        // Proceed to checkout
        cartPage.checkout();
        
        // Fill checkout information
        checkoutPage.enterCheckoutInfo("John", "Doe", "12345");
        checkoutPage.continueToOverview();
        
        // Complete purchase
        checkoutPage.finishPurchase();
        
        // Verify order completion
        Assert.assertTrue(checkoutPage.isOrderComplete(), "Order was not completed successfully");
    }
}
