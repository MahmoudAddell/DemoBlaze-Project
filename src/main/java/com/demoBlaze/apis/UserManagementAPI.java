package com.demoBlaze.apis;

import com.demoBlaze.Utils.logs.LogsManager;
import com.demoBlaze.validations.Verification;
import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.HashMap;
import java.util.Map;

public class UserManagementAPI {
    RequestSpecification requestSpecification;
    Response response;
    Verification verification ;

    public UserManagementAPI() {
        requestSpecification = RestAssured.given();
        verification = new Verification();
    }

    private static final String ProductsList_endpoint = "/entries";




    @Step("Get products list")
    public UserManagementAPI getProductsList() {
        response = requestSpecification.spec(Builder.getUserManagementSpecification(new HashMap<>()))
                .get(ProductsList_endpoint);
        LogsManager.logInfo(response.asPrettyString());
        return this;
    }


}
