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
@Story("User Payment Management")
@Severity(SeverityLevel.CRITICAL)
@Owner("Mahmoud Adel")
@UITest
public class CartTest extends BaseTest {
    String Timestamp = TimeManager.getSimpleTimeStamp();


@Test
@Description("E2E Test Case")
    public void ValidateCheckoutWithoutLoginTC() {
    new NavigationBarComponent(driver)
            .clickProducts()
            .clickOnProduct(testdata.getJsonReader("product1.name"))
            .clickAddToCart()
            .acceptAlert()
            .validateProductDetails(
                    testdata.getJsonReader("product1.name"),
                    testdata.getJsonReader("product1.price")
            )
            .proceedToCart()
            .verifyProductDetails(
                    testdata.getJsonReader("product1.name"),
                    testdata.getJsonReader("product1.priceT"),
                    testdata.getJsonReader("product1.total")
            )
            .proceedToCheckout()
            .enterUserDetails(
                    testdata.getJsonReader("pay.name"),
                    testdata.getJsonReader("pay.country"),
                    testdata.getJsonReader("pay.city"),
                    testdata.getJsonReader("pay.credit_card"),
                    testdata.getJsonReader("pay.month"),
                    testdata.getJsonReader("pay.year")
            )
            .clickPurchase()
            .verifyPurchaseMessage(testdata.getJsonReader("messages.purchaseSuccess"));
}

    @Test
    @Description("Test the Login process")
    public void ValidateLoginTC() {
        new NavigationBarComponent(driver)

                .Navigate()
                .clickSign()
                .fillRegistrationForm(testdata.getJsonReader("register.name")+ Timestamp + "@example.com", testdata.getJsonReader("register.password"))
                .clickSignUp()
                .acceptAllert()
                .clickLogin()
                .fillLoginForm(testdata.getJsonReader("login.name")+ Timestamp + "@example.com", testdata.getJsonReader("login.password"))
                .clickLogin()
                .validateUsernameLabel(testdata.getJsonReader("login.Vname")+ Timestamp + "@example.com");
    }

    @Test (dependsOnMethods = {"ValidateLoginTC"})
    @Description("E2E Test Case")
    public void ValidateCheckoutWithLoginTC() {
        new NavigationBarComponent(driver)

                .clickProducts()
                .clickOnProduct(testdata.getJsonReader("product1.name"))
                .clickAddToCart()
                .acceptAlert()
                .validateProductDetails(
                        testdata.getJsonReader("product1.name"),
                        testdata.getJsonReader("product1.price")
                )
                .proceedToCart()
                .verifyProductDetails(
                        testdata.getJsonReader("product1.name"),
                        testdata.getJsonReader("product1.priceT"),
                        testdata.getJsonReader("product1.total")
                )
                .proceedToCheckout()
                .enterUserDetails(
                        testdata.getJsonReader("pay.name"),
                        testdata.getJsonReader("pay.country"),
                        testdata.getJsonReader("pay.city"),
                        testdata.getJsonReader("pay.credit_card"),
                        testdata.getJsonReader("pay.month"),
                        testdata.getJsonReader("pay.year")
                )
                .clickPurchase()
                .verifyPurchaseMessage(testdata.getJsonReader("messages.purchaseSuccess"));
    }


    @BeforeClass
    public void Setup() {

        testdata = new JsonReader("cart-data");
        driver = new GUIdriver();
        new NavigationBarComponent(driver).Navigate();
    }



    @AfterClass
    public void tearDown() {
        driver.quitdriver();
    }
}
