package com.demoBlaze.tests.API;

import com.demoBlaze.Utils.dataReader.JsonReader;
import com.demoBlaze.apis.UserManagementAPI;
import com.demoBlaze.tests.BaseTest;
import io.qameta.allure.*;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

@Epic("Products Management")
@Feature("API Products Management")
@Story("Get Products List")
@Severity(SeverityLevel.CRITICAL)
@Owner("Mahmoud Adel")

public class ProductAPITest extends BaseTest {

    @Description("Get all Product details")
    @Test
    public void verifyProductsList() {
        new UserManagementAPI()
                .getProductsList();
    }




}
