package com.demoBlaze.tests.UI;

import com.demoBlaze.Utils.TimeManager;
import com.demoBlaze.Utils.dataReader.JsonReader;
import com.demoBlaze.drivers.GUIdriver;
import com.demoBlaze.drivers.UITest;
import com.demoBlaze.pages.components.NavigationBarComponent;
import com.demoBlaze.tests.BaseTest;
import io.qameta.allure.*;
import org.testng.annotations.*;

@Epic("DemoBlaze Automation Exercise")
@Feature("UI User Management")
@Story("User Registration")
@Severity(SeverityLevel.CRITICAL)
@Owner("Mahmoud Adel")
@UITest
public class RegisterTest extends BaseTest {
    String Timestamp = TimeManager.getSimpleTimeStamp();


    @Test
    @Description("Test the registration process")
    public void ValidateregisterTC() {

        new NavigationBarComponent(driver)
                .Navigate()
                .clickSign()
                .fillRegistrationForm(testdata.getJsonReader("name")+ Timestamp + "@example.com", testdata.getJsonReader("password"))
                .clickSignUp()
                .acceptAllert();
    }

    @BeforeClass
    public void Setup() {

        testdata = new JsonReader("register-data");
        driver = new GUIdriver();
        new NavigationBarComponent(driver).Navigate();
    }



    @AfterClass
    public void tearDown() {
        driver.quitdriver();
    }
}
