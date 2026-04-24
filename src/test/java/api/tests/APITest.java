package api.tests;

import io.restassured.RestAssured;
import org.testng.annotations.Test;
import api.base.BaseAPITest;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class APITest extends BaseAPITest {

    @Test
    public void getUsers() {
        given()
                .when()
                .get("/users")
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0));
    }

    @Test
    public void createPost() {
        given()
                .body("{\"title\": \"Test Post\", \"body\": \"This is a test post\", \"userId\": 1}")
                .when()
                .post("/posts")
                .then()
                .statusCode(201)
                .body("id", notNullValue());
    }
}