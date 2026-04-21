package com.demoBlaze.pages;

import com.demoBlaze.Utils.dataReader.PropertyReader;
import com.demoBlaze.Utils.logs.LogsManager;
import com.demoBlaze.drivers.GUIdriver;
import com.demoBlaze.pages.components.NavigationBarComponent;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class ProductsPageDetails {
    private final GUIdriver driver ;
    public NavigationBarComponent navigationBarComponent;

    public ProductsPageDetails(GUIdriver driver) {
        this.driver = driver;
        navigationBarComponent = new NavigationBarComponent(driver);

    }

    private final String productDetailsEndpoint = "/prod.html?idp_=1";
    //locators
     private final By productName = By.tagName("h2");
     private final By productPrice = By.tagName("h3");
     private final By addToCartButton = By.xpath("//a[.='Add to cart']");
     private final By cartButton = By.id("cartur");

    //methods
    @Step("navigate to the product details page")
    public ProductsPageDetails navigate(){
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb") + productDetailsEndpoint);
        return this;
    }

    @Step("click on the add to cart button")
    public ProductsPageDetails clickAddToCart(){
        driver.element().click(addToCartButton);
        return this;
    }

    @Step("accept alert message")
    public ProductsPageDetails acceptAlert(){
        driver.alert().acceptAlert();
        return this;
    }

    @Step("navigate to the cart page")
    public CartPage proceedToCart() {
        driver.element().click(cartButton);
        return new CartPage(driver);
    }

    //validation
    @Step("validate that the product details are correct")
    public ProductsPageDetails validateProductDetails(String Pname , String Pprice){
     String actualname = driver.element().getText(productName);
     String actualPrice = driver.element().getText(productPrice);
     LogsManager.logInfo("product details : " + actualname + " , " + "Price" + actualPrice);
     driver.validation().Equals(actualname, Pname, "product name is not correct");
     driver.validation().Equals(actualPrice, Pprice, "product price is not correct");
     return this;
    }

}
