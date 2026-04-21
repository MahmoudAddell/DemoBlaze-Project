package com.demoBlaze.pages.components;

import com.demoBlaze.Utils.dataReader.PropertyReader;
import com.demoBlaze.Utils.logs.LogsManager;
import com.demoBlaze.drivers.GUIdriver;
import com.demoBlaze.pages.CartPage;
import com.demoBlaze.pages.LoginAlert;
import com.demoBlaze.pages.ProductsPage;
import com.demoBlaze.pages.SignUpAlert;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class NavigationBarComponent {
    private final GUIdriver driver;

    public NavigationBarComponent(GUIdriver driver) {
        this.driver = driver;
    }
    private final By usernameLabel = By.id("nameofuser");
    //locators
private final By homeLink = By.xpath("//a[@href=\"index.html\"]");

private final By cartLink = By.id("cartur");
private final By LoginLink = By.id("login2");
private final By SignLink = By.id("signin2");
private final By productsLink = By.xpath("//a[@href=\"index.html\"]");










    //action
    @Step("Navigate to the base URL")
public NavigationBarComponent Navigate() {
    driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb"));
    return this;
}

@Step("Click on the Home link")
public NavigationBarComponent clickHome() {
    driver.element().click(homeLink);
    return this;
    }

@Step("Click on the Products link")
public ProductsPage clickProducts() {
    driver.element().click(productsLink);
    return new ProductsPage(driver);
    }
@Step("Click on the Cart link")
public CartPage clickCart() {
    driver.element().click(cartLink);
    return new CartPage(driver);
    }
    @Step("Click on the Login link")
    public LoginAlert clickLogin() {
        driver.element().click(LoginLink);
        return new LoginAlert(driver);
    }
    @Step("Click on the Sign link")
    public SignUpAlert clickSign() {
        driver.element().click(SignLink);
        return new SignUpAlert(driver);
    }

    //validations
    @Step("Verify that the username label is visible")
    public NavigationBarComponent validateUsernameLabel(String expectedUsername) {
        String actualUsername = driver.element().getText(usernameLabel);
        LogsManager.logInfo("Actual username: " + actualUsername);
        driver.verification().Equals(actualUsername, expectedUsername, "Username label text does not match");
        return this;
    }

}
