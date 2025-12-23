package com.praktikum.rest.tests;

import com.praktikum.rest.utils.TestDataGenerator;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.util.Map;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class FakerDataTests extends BaseTest {

    @BeforeMethod
    public void setupMethod() {
        useJSONPlaceholderAPI();
    }

    @Test
    public void testCreateUserWithFakerData() {
        Map<String, Object> userData = TestDataGenerator.generateUserData();

        System.out.println("Generated User Data:");
        System.out.println("Name: " + userData.get("name"));
        System.out.println("Username: " + userData.get("username"));
        System.out.println("Email: " + userData.get("email"));

        given()
                .contentType(ContentType.JSON)
                .body(userData)
                .when()
                .post("/users")
                .then()
                .statusCode(201)
                .contentType(ContentType.JSON)
                .body("name", equalTo(userData.get("name")))
                .body("username", equalTo(userData.get("username")))
                .body("email", equalTo(userData.get("email")))
                .body("id", notNullValue());
    }

    @Test
    public void testCreateMultipleUsersWithFaker() {
        for (int i = 0; i < 2; i++) {
            Map<String, Object> userData = TestDataGenerator.generateUserData();

            System.out.println("Creating user " + (i+1) + ": " + userData.get("name"));
            given()
                    .contentType(ContentType.JSON)
                    .body(userData)
                    .when()
                    .post("/users")
                    .then()
                    .statusCode(201)
                    .body("name", equalTo(userData.get("name")))
                    .body("username", equalTo(userData.get("username")))
                    .body("id", notNullValue());
        }
    }

    @Test
    public void testCreateUserWithIndonesianData() {
        Map<String, Object> userData = TestDataGenerator.generateUserData();

        String userName = (String) userData.get("name");
        String userEmail = (String) userData.get("email");

        System.out.println("Indonesian User Data:");
        System.out.println("Nama: " + userName);
        System.out.println("Email: " + userEmail);

        given()
                .contentType(ContentType.JSON)
                .body(userData)
                .when()
                .post("/users")
                .then()
                .statusCode(201)
                .body("name", equalTo(userName))
                .body("email", equalTo(userEmail));
    }

    @Test
    public void testCreateUserWithCompanyData() {
        Map<String, Object> userData = TestDataGenerator.generateUserData();
        Map<String, Object> companyData = TestDataGenerator.generateCompanyData();

        userData.put("company", companyData);

        System.out.println("User with Company Data:");
        System.out.println("User: " + userData.get("name"));
        System.out.println("Company: " + companyData.get("name"));
        System.out.println("Catchphrase: " + companyData.get("catchPhrase"));

        given()
                .contentType(ContentType.JSON)
                .body(userData)
                .when()
                .post("/users")
                .then()
                .statusCode(201)
                .body("name", equalTo(userData.get("name")))
                .body("company.name", equalTo(companyData.get("name")))
                .body("username", equalTo(userData.get("username")))
                .body("email", equalTo(userData.get("email")))
                .body("id", notNullValue());
    }

    @Test
    public void testCreateUserWithAddress() {
        Map<String, Object> userData = TestDataGenerator.generateUserWithAddress();

        @SuppressWarnings("unchecked")
        Map<String, Object> address = (Map<String, Object>) userData.get("address");

        System.out.println("User with Address:");
        System.out.println("Name: " + userData.get("name"));
        System.out.println("Street: " + address.get("street"));
        System.out.println("City: " + address.get("city"));

        given()
                .contentType(ContentType.JSON)
                .body(userData)
                .when()
                .post("/users")
                .then()
                .statusCode(201)
                .body("name", equalTo(userData.get("name")))
                .body("address.street", equalTo(address.get("street")))
                .body("address.city", equalTo(address.get("city")));
    }

    @Test
    public void testDataVariationWithFaker() {
        String[] testTypes = {"basic", "with-address", "with-company"};

        for (String testType : testTypes) {
            Map<String, Object> userData;

            switch (testType) {
                case "with-address":
                    userData = TestDataGenerator.generateUserWithAddress();
                    break;
                case "with-company":
                    userData = TestDataGenerator.generateUserData();
                    if (!userData.containsKey("company")) {
                        userData.put("company", TestDataGenerator.generateCompanyData());
                    }
                    break;
                default:
                    userData = TestDataGenerator.generateUserData();
            }

            System.out.println("Test Type: " + testType);
            System.out.println("User: " + userData.get("name"));
            given()
                    .contentType(ContentType.JSON)
                    .body(userData)
                    .when()
                    .post("/users")
                    .then()
                    .statusCode(201)
                    .body("name", not(emptyOrNullString()))
                    .body("id", notNullValue());
        }
    }
}