package com.praktikum.rest.tests;

import io.restassured.http.ContentType;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;

public class UserAPITests extends BaseTest{
    @BeforeMethod
    public void setupMethod() {
        useJSONPlaceholderAPI();
    }

    @Test
    public void testGetAllUsers() {
        given()
                .contentType(ContentType.JSON)
                .when()
                .get("/users")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("size()", greaterThan(0))
                .body("[0].id", notNullValue())
                .body("[0].name", not(emptyOrNullString()))
                .body("[0].email", not(emptyOrNullString()))
                .body("[0].username", not(emptyOrNullString()));
    }

    @Test
    public void testGetUserById() {
        given()
                .contentType(ContentType.JSON)
                .pathParam("id", 1)
                .when()
                .get("/users/{id}")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("id", equalTo(1))
                .body("name", equalTo("Leanne Graham"))
                .body("email", equalTo("Sincere@april.biz"))
                .body("username", equalTo("Bret"));
    }

    @Test
    public void testGetUserNotFound() {
        given()
                .contentType(ContentType.JSON)
                .pathParam("id", 999)
                .when()
                .get("/users/{id}")
                .then()
                .statusCode(404);
    }

    @Test
    public void testCreateUser() {
        String requestBody = """
        {
            "name": "John Doe",
                "username": "johndoe",
                "email": "john.doe@example.com",
                "address": {
            "street": "123 Main St",
                    "city": "Anytown"
        },
            "phone": "1-555-123-4567",
                "website": "johndoe.com",
                "company": {
            "name": "ABC Company",
                    "catchPhrase": "Best company ever"
        }
        }
        """;
    
        given()
        .contentType(ContentType.JSON)
        .body(requestBody)
        .when()
        .post("/users")
        .then()
        .statusCode(201)
        .contentType(ContentType.JSON)
        .body("name", equalTo("John Doe"))
        .body("username", equalTo("johndoe"))
        .body("email", equalTo("john.doe@example.com"))
        .body("id", notNullValue());
        }
    
        @Test
        public void testUpdateUser() {
        String requestBody = """
        {
        "name": "John Updated",
        "username": "johnupdated",
        "email": "john.updated@example.com"
        }
        """;

        given()
                .contentType(ContentType.JSON)
                .pathParam("id", 1)
                .body(requestBody)
                .when()
                .put("/users/{id}")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("name", equalTo("John Updated"))
                .body("username", equalTo("johnupdated"))
                .body("email", equalTo("john.updated@example.com"))
                .body("id", equalTo(1));
    }

    @Test
    public void testDeleteUser() {
        given()
                .contentType(ContentType.JSON)
                .pathParam("id", 1)
                .when()
                .delete("/users/{id}")
                .then()
                .statusCode(200);
    }
}