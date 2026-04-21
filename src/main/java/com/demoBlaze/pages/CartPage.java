package com.demoBlaze.pages;

import com.demoBlaze.Utils.dataReader.PropertyReader;
import com.demoBlaze.Utils.logs.LogsManager;
import com.demoBlaze.drivers.GUIdriver;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CartPage {
    private GUIdriver driver ;

    public CartPage(GUIdriver driver) {
        this.driver = driver;
    }

    //variables

   private String cartEndpoint = "/cart.html";

    //locators

    private final By placeorderButton = By.xpath("//button[.='Place Order']");
    private final By totalPrice = By.id("totalp");
    private final By userName = By.id("name");
    private final By Country = By.id("country");
    private final By City = By.id("city");
    private final By CreditCard = By.id("card");
    private final By Month = By.id("month");
    private final By Year = By.id("year");
    private final By purchaseButton = By.xpath("//button[.='Purchase']");
    private final By purchaseMessage = By.xpath("//h2[.='Thank you for your purchase!']");


    // dynamicLocators

    private By productNameLocator(String productName){
        return By.xpath("//tr[@class='success']/td[.='"+productName+"']");
    }
    private By productPriceLocator(String productName){
        return By.xpath("//tr[@class='success']/td[.='"+productName+"']/following::td");
    }

    private By removeProduct(String productName){
        return By.xpath("//tr[@class='success']/td[.='"+productName+"']/following::td/a");
    }

    //methods
    @Step("navigate to the product details page")
    public CartPage navigate(){
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb") + cartEndpoint);
        return this;
    }

    @Step("proceed to checkout")
   public CartPage proceedToCheckout(){
        driver.element().click(placeorderButton);
        return this;
    }
    @Step("enter user details")
    public CartPage enterUserDetails(String name , String country , String city , String creditCard, String month, String year){
        driver.element().type(userName,name);
        driver.element().type(Country,country);
        driver.element().type(City,city);
        driver.element().type(CreditCard,creditCard);
        driver.element().type(Month,month);
        driver.element().type(Year,year);
        return this ;

    }
    @Step("click on the purchase button")
    public CartPage clickPurchase(){
        driver.element().click(purchaseButton);
        return this ;
    }

    @Step("remove product from cart")
    public CartPage RemoveProduct(String productName){
        driver.element().click(removeProduct(productName));
        return this ;
    }

    //validations
    @Step("verify product details")
    public CartPage verifyProductDetails(String productName , String productPrice  , String productTotal)
    {
        String actualName = driver.element().getText(productNameLocator(productName));
        String actualPrice = driver.element().getText(productPriceLocator(productName));

        String actualTotal = driver.element().getText(totalPrice);

        LogsManager.logInfo("Cart Product Details: Name=" + actualName + ", Price=" + actualPrice + ", Total=" + actualTotal);

        driver.validation().Equals(actualName, productName, "product name is not correct")
                .Equals(actualPrice,productPrice,"product price is not correct")
                .Equals(actualTotal,productTotal,"product total is not correct");
        return this;
    }
@Step("verify purchase message")
    public CartPage verifyPurchaseMessage(String Message) {
    String actualMessage = driver.element().getText(purchaseMessage);
    LogsManager.logInfo("Purchase Message: " + actualMessage);
    driver.verification().Equals(actualMessage, Message, "purchase message is not correct");
    return this;
}

}
