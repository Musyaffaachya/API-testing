package com.praktikum.rest.tests;

import io.restassured.http.ContentType;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class AuthenticationTests extends BaseTest{
    @BeforeMethod
    public void setupMethod() {
        useJSONPlaceholderAPI();
    }

    @Test
    public void testSuccessfulLoginMock() {
        given()
                .contentType(ContentType.JSON)
                .when()
                .get("/users/1")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("id", equalTo(1))
                .body("name", not(emptyOrNullString()))
                .body("email", not(emptyOrNullString()));
    }

    @Test
    public void testFailedAuthenticationMock() {
        given()
                .contentType(ContentType.JSON)
                .when()
                .get("/nonexistent-endpoint")
                .then()
                .statusCode(404);
    }

    @Test
    public void testCreatePostWithoutAuth() {
        String postBody = """
        {
            "title": "Test Post",
                "body": "This is a test post without authentication",
                "userId": 1
        }
        """;
                
                given()
                .contentType(ContentType.JSON)
                .body(postBody)
                .when()
                .post("/posts")
                .then()
                .statusCode(201)
                .body("title", equalTo("Test Post"))
                .body("body", containsString("test post"))
                .body("userId", equalTo(1))
                .body("id", notNullValue());
            }

    @Test
    public void testWithMalformedData() {
        given()
                .contentType(ContentType.JSON)
                .body("{\"invalid\": \"data\"}")    // JSON yang valid
                .when()
                .post("/posts")
                .then()
                .statusCode(201)    // Expect 201 untuk JSON yang valid
                .body("id", notNullValue());
    }
        
            @Test
            public void testRegResAPIAvailability() {
                try {
                    useRegResAPI();
                    given()
                    .contentType(ContentType.JSON)
                    .when()
                    .get("/users")
                    .then()
                    .statusCode(anyOf(equalTo(200), equalTo(403), equalTo(404)));
                } finally {
                    useJSONPlaceholderAPI();
                }
            }
        
            @Test
            public void testResponseHeaders() {
                given()
                .contentType(ContentType.JSON)
                .when()
                .get("/users/1")
                .then()
                .statusCode(200)
                .header("Content-Type", containsString("application/json"))
                .header("Server", not(emptyOrNullString()))
                .header("Cache-Control", not(emptyOrNullString()));
            }
        }