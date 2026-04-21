package com.demoBlaze.pages;

import com.demoBlaze.Utils.dataReader.PropertyReader;
import com.demoBlaze.Utils.logs.LogsManager;
import com.demoBlaze.drivers.GUIdriver;
import com.demoBlaze.pages.components.NavigationBarComponent;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class LoginAlert {
    private final GUIdriver driver;

    public LoginAlert(GUIdriver driver) {
        this.driver = driver;
    }

    //locators
    private final String loginEndpoint = "/index.html";
    private final By userNameInput = By.id("loginusername");
    private final By passwordInput = By.id("loginpassword");
    private final By loginButton = By.xpath("//button[.='Log in']");

    //actions
    @Step("navigate to the login page")
    public LoginAlert navigate() {
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb") + loginEndpoint);
        return this;
    }

    @Step("Enter Login Form")
    public LoginAlert fillLoginForm(String name, String password) {
        driver.element().type(userNameInput, name);
        driver.element().type(passwordInput, password);
        return this;
    }

    @Step("Click on the Login button")
    public NavigationBarComponent clickLogin() {
        driver.element().click(loginButton);
        return new NavigationBarComponent(driver);
    }



    //validations

}
