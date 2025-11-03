package com.ecommerce.tests;

import com.ecommerce.base.BaseTest;
import com.ecommerce.pages.HomePage;
import com.ecommerce.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductTest extends BaseTest {
    private LoginPage loginPage;
    private HomePage homePage;

    @BeforeMethod
    public void setupTest() {
        loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        homePage = new HomePage(driver);
    }

    @Test(priority = 1)
    public void testProductCount() {
        int productCount = homePage.getProductCount();
        Assert.assertTrue(productCount > 0, "No products found on the page");
    }

    @Test(priority = 2)
    public void testAddProductToCart() {
        String productName = "Sauce Labs Backpack";
        homePage.addProductToCart(productName);
        // Add assertions to verify product is added to cart
    }
}
