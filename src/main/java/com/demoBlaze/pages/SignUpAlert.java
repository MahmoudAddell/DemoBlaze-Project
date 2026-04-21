package com.demoBlaze.pages;

import com.demoBlaze.Utils.dataReader.PropertyReader;
import com.demoBlaze.drivers.GUIdriver;
import com.demoBlaze.pages.components.NavigationBarComponent;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class SignUpAlert {
private final GUIdriver driver;
    public SignUpAlert(GUIdriver driver) {
        this.driver = driver;
    }



    //locators
    private final String SignUpEndpoint = "/index.html";

private final By UserName = By.id("sign-username");
private final By passwordInput = By.id("sign-password");
private final By createAccountButton = By.xpath("//button[.='Sign up']");




    //actions
    @Step("navigate to the sign up page")
    public SignUpAlert navigate() {
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb") + SignUpEndpoint);
        return this;
    }



@Step("Enter Registration Form")
public SignUpAlert fillRegistrationForm(String name , String password) {
    driver.element().type(UserName, name);
    driver.element().type(passwordInput, password);
    return this;
}

@Step("Click on the Create Account button")
public SignUpAlert clickSignUp() {
    driver.element().click(createAccountButton);
    return this;
}
@Step("accept sign up allert")
public NavigationBarComponent acceptAllert(){
    driver.alert().acceptAlert();
    return new NavigationBarComponent(driver);

}



    //validations
@Step("verify user exists Allert")
    public SignUpAlert verifyUserExists(String ExpectedText){
   String ActualText =  driver.alert().getAlertText();
   driver.validation().Equals(ActualText, ExpectedText, "Alert text is not correct");
   return this;
}
//This user already exist.
}
