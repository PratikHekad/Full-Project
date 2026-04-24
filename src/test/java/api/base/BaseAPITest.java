package api.base;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeSuite;

public class BaseAPITest {

    protected RequestSpecification requestSpec;

    @BeforeSuite
    public void setupRestAssured() {
        // Set base URI to JSONPlaceholder - free REST API with no authentication
        // required
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        // Build request specification with common headers and settings
        requestSpec = new RequestSpecBuilder()
                .setContentType("application/json")
                .addHeader("Accept", "application/json")
                .addHeader("User-Agent", "AutomationTest/1.0")
                .setRelaxedHTTPSValidation()
                .build();

        RestAssured.requestSpecification = requestSpec;
    }
}
