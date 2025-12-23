package com.praktikum.rest.tests;

import com.praktikum.rest.config.TestConfig;
import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import org.testng.annotations.BeforeClass;

public class BaseTest {
    @BeforeClass
    public void setup() {
        RestAssured.baseURI = TestConfig.BASE_URL;
        RestAssured.filters(
                new RequestLoggingFilter(),
                new ResponseLoggingFilter()
        );
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
        RestAssured.requestSpecification = RestAssured.given()
                .header("Content-Type", "application/json")
                .header("Accept", "application/json");
    }

    protected void useRegResAPI() {
        RestAssured.baseURI = TestConfig.REQRES_BASE_URL;
        RestAssured.requestSpecification = RestAssured.given()
                .header(TestConfig.API_KEY_HEADER, TestConfig.API_KEY)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json");
    }

    protected void useJSONPlaceholderAPI() {
        RestAssured.baseURI = TestConfig.BASE_URL;
        RestAssured.requestSpecification = RestAssured.given()
                .header("Content-Type", "application/json")
                .header("Accept", "application/json");
    }
}