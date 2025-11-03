package com.ecommerce.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutPage extends BasePage {
    
    @FindBy(id = "first-name")
    private WebElement firstNameField;
    
    @FindBy(id = "last-name")
    private WebElement lastNameField;
    
    @FindBy(id = "postal-code")
    private WebElement zipCodeField;
    
    @FindBy(id = "continue")
    private WebElement continueButton;
    
    @FindBy(id = "finish")
    private WebElement finishButton;
    
    @FindBy(className = "complete-header")
    private WebElement completeHeader;
    
    @FindBy(className = "cart_button")
    private WebElement backHomeButton;

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void enterCheckoutInfo(String firstName, String lastName, String zipCode) {
        type(firstNameField, firstName);
        type(lastNameField, lastName);
        type(zipCodeField, zipCode);
    }

    public void continueToOverview() {
        click(continueButton);
    }

    public void finishPurchase() {
        click(finishButton);
    }

    public boolean isOrderComplete() {
        return completeHeader.isDisplayed() && 
               completeHeader.getText().equals("THANK YOU FOR YOUR ORDER");
    }
    
    public void backToHome() {
        click(backHomeButton);
    }
}
