package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CartPage extends BasePage {
    
    @FindBy(className = "cart_item")
    private List<WebElement> cartItems;
    
    @FindBy(id = "checkout")
    private WebElement checkoutButton;
    
    @FindBy(className = "inventory_item_name")
    private List<WebElement> productNames;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProductInCart(String productName) {
        for (WebElement item : cartItems) {
            if (item.getText().contains(productName)) {
                return true;
            }
        }
        return false;
    }

    public void removeProductFromCart(String productName) {
        for (WebElement item : cartItems) {
            if (item.getText().contains(productName)) {
                item.findElement(By.xpath(".//button[contains(@class, 'cart_button')]")).click();
                break;
            }
        }
    }

    public void checkout() {
        click(checkoutButton);
    }
}
