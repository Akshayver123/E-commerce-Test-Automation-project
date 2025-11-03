package com.ecommerce.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class HomePage extends BasePage {
    
    public HomePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
    
    @FindBy(className = "inventory_item")
    private List<WebElement> productItems;
    
    @FindBy(className = "shopping_cart_link")
    private WebElement cartIcon;
    
    @FindBy(className = "product_sort_container")
    private WebElement sortDropdown;
    
    @FindBy(className = "inventory_item_name")
    private List<WebElement> productNames;

    public int getProductCount() {
        return productItems.size();
    }

    public void addProductToCart(String productName) {
        for (WebElement item : productItems) {
            if (item.getText().contains(productName)) {
                item.findElement(org.openqa.selenium.By.xpath(".//button[contains(@class, 'btn_inventory')]")).click();
                break;
            }
        }
    }

    public void goToCart() {
        click(cartIcon);
    }
}
