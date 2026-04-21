package com.demoBlaze.tests.UI;

import com.demoBlaze.Utils.TimeManager;
import com.demoBlaze.Utils.dataReader.JsonReader;
import com.demoBlaze.drivers.GUIdriver;
import com.demoBlaze.drivers.UITest;
import com.demoBlaze.pages.components.NavigationBarComponent;
import com.demoBlaze.tests.BaseTest;
import io.qameta.allure.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
@Epic("DemoBlaze Automation Exercise")
@Feature("UI User Management")
@Story("User Login")
@Severity(SeverityLevel.CRITICAL)
@Owner("Mahmoud Adel")
@UITest
public class LoginTest extends BaseTest {
    String Timestamp = TimeManager.getSimpleTimeStamp();

    @Test
    @Description("Test the Login process")
    public void ValidateLoginTC() {

        new NavigationBarComponent(driver)
                .Navigate()
                .clickSign()
                .fillRegistrationForm(testdata.getJsonReader("name")+ Timestamp + "@example.com", testdata.getJsonReader("password"))
                .clickSignUp()
                .acceptAllert()
                .clickLogin()
                .fillLoginForm(testdata.getJsonReader("name")+ Timestamp + "@example.com", testdata.getJsonReader("password"))
                .clickLogin()
                .validateUsernameLabel(testdata.getJsonReader("Vname")+ Timestamp + "@example.com");
    }

    @BeforeClass
    public void Setup() {

        testdata = new JsonReader("login-data");
        driver = new GUIdriver();
        new NavigationBarComponent(driver).Navigate();
    }



    @AfterClass
    public void tearDown() {
        driver.quitdriver();
    }
}
