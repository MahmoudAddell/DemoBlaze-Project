package com.demoBlaze.pages;

import com.demoBlaze.Utils.dataReader.PropertyReader;
import com.demoBlaze.Utils.logs.LogsManager;
import com.demoBlaze.drivers.GUIdriver;
import com.demoBlaze.pages.components.NavigationBarComponent;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class ProductsPage {
    private final GUIdriver driver;
    public NavigationBarComponent navigationBarComponent;


    public ProductsPage(GUIdriver driver) {

        this.driver = driver;
         navigationBarComponent = new NavigationBarComponent(driver);

    }

    //variables
     private final String productpageEndpoint = "/index.html";

    //locators

    //dynamicLocators



    private By ProductName(String productName){
        return By.xpath("//a[@class=\"hrefch\"][.='"+productName+"']");
    }

    private By ProductPrice(String productName){
        return By.xpath("//div[@class='card-block']//a[.='"+productName+"']/following::h5");
    }




    //methods
    @Step("navigate to the products page")
      public ProductsPage navigate() {
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb") + productpageEndpoint);
        return this;
}


@Step("click on the product: {productName}")
public ProductsPageDetails clickOnProduct(String productName) {
    driver.element().click(ProductName(productName));
    return new ProductsPageDetails(driver);
}










    //validations
    @Step("validate product details for product: {productName} with price: {productPrice}")
    public ProductsPage validateProductDetails (String productName ,String productPrice){
        String actualProductName = driver.element().hover(ProductName(productName)).getText(ProductName(productName));
        String actualProductPrice = driver.element().hover(ProductName(productName)).getText(this.ProductPrice(productName));
        LogsManager.logInfo("Validating product details for product: " + productName , "with price: " + productPrice);
        driver.validation().Equals(actualProductName, productName , "Product name does not Match");
        driver.validation().Equals(actualProductPrice, productPrice , "Product price does not Match");
        return this;
    }


}
