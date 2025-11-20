package ru.vladislav.naujava.controllerTest;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class UserControllerRestAssuredTest {

    @LocalServerPort
    private int port;

    @BeforeEach
    void setUp() {
        RestAssured.port = port;
        RestAssured.baseURI = "http://localhost";
    }

    @Test
    void getUserByUsername_UserExists_ReturnsUser() {
        given()
                .param("username", "admin")
                .when()
                .get("/api/users/by-username")
                .then()
                .statusCode(200)
                .body("username", equalTo("admin"));
    }

    @Test
    void getUserByUsername_UserNotExists_Returns404() {
        given()
                .param("username", "nonexistentuser")
                .when()
                .get("/api/users/by-username")
                .then()
                .statusCode(404);
    }

    @Test
    void getUserByUsername_WithoutUsernameParam_Returns400() {
        given()
                .when()
                .get("/api/users/by-username")
                .then()
                .statusCode(400);
    }

    @Test
    void addUser_ValidUser_ReturnsUser() {
        String userJson = """
            {
                "username": "testuser_restassured",
                "password": "password123",
                "email": "test@example.com",
                "fullName": "Test User"
            }
            """;

        given()
                .contentType(ContentType.JSON)
                .body(userJson)
                .when()
                .post("/api/users")
                .then()
                .statusCode(200)
                .body("username", equalTo("testuser_restassured"))
                .body("email", equalTo("test@example.com"))
                .body("fullName", equalTo("Test User"));
    }

    @Test
    void addUser_DuplicateUsername_Returns400() {
        String userJson = """
            {
                "username": "admin",
                "password": "password123",
                "email": "admin2@example.com",
                "fullName": "Admin User"
            }
            """;

        given()
                .contentType(ContentType.JSON)
                .body(userJson)
                .when()
                .post("/api/users")
                .then()
                .statusCode(400);
    }

    @Test
    void addUser_EmptyUsername_Returns400() {
        String userJson = """
            {
                "username": "",
                "password": "password123",
                "email": "test@example.com",
                "fullName": "Test User"
            }
            """;

        given()
                .contentType(ContentType.JSON)
                .body(userJson)
                .when()
                .post("/api/users")
                .then()
                .statusCode(400);
    }

    @Test
    void userExists_UserExists_ReturnsTrue() {
        given()
                .param("username", "admin")
                .when()
                .get("/api/users/exists")
                .then()
                .statusCode(200)
                .body(equalTo("true"));
    }

    @Test
    void userExists_UserNotExists_ReturnsFalse() {
        given()
                .param("username", "nonexistentuser123")
                .when()
                .get("/api/users/exists")
                .then()
                .statusCode(200)
                .body(equalTo("false"));
    }

    @Test
    void userExists_WithoutUsernameParam_Returns400() {
        given()
                .when()
                .get("/api/users/exists")
                .then()
                .statusCode(400);
    }
}