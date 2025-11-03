package com.ecommerce.tests;

import com.ecommerce.base.BaseTest;
import com.ecommerce.pages.CartPage;
import com.ecommerce.pages.HomePage;
import com.ecommerce.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {
    private LoginPage loginPage;
    private HomePage homePage;
    private CartPage cartPage;

    @BeforeMethod
    public void setupTest() {
        loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        homePage = new HomePage(driver);
        cartPage = new CartPage(driver);
    }

    @Test(priority = 1)
    public void testAddToCart() {
        String productName = "Sauce Labs Backpack";
        homePage.addProductToCart(productName);
        homePage.goToCart();
        Assert.assertTrue(cartPage.isProductInCart(productName), "Product not found in cart");
    }

    @Test(priority = 2)
    public void testRemoveFromCart() {
        // First add an item to cart
        String productName = "Sauce Labs Bike Light";
        homePage.addProductToCart(productName);
        homePage.goToCart();
        
        // Now remove it
        cartPage.removeProductFromCart(productName);
        Assert.assertFalse(cartPage.isProductInCart(productName), "Product should be removed from cart");
    }
}
