package com.api.automation.tests;

import com.api.automation.base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ProductApiTest extends BaseTest {

    @Test(description = "Verify product API returns HTTP 200")
    public void verifyProductStatusCode() {
        given()
                .spec(requestSpecification)
        .when()
                .get("/1")
        .then()
                .statusCode(200);
    }

    @Test(description = "Verify product response headers and response time")
    public void verifyResponseHeadersAndTime() {
        given()
                .spec(requestSpecification)
        .when()
                .get("/1")
        .then()
                .statusCode(200)
                .contentType(containsString("application/json"))
                .time(lessThan(5000L));
    }

    @Test(description = "Validate product fields in the JSON response")
    public void verifyProductDetails() {
        given()
                .spec(requestSpecification)
        .when()
                .get("/1")
        .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("title", equalTo("Essence Mascara Lash Princess"))
                .body("description", containsString("popular mascara"))
                .body("price", equalTo(9.99f))
                .body("rating", greaterThan(0.0f))
                .body("category", equalTo("beauty"))
                .body("brand", equalTo("Essence"));
    }

    @Test(description = "Extract and validate product data using REST Assured response")
    public void extractProductDetails() {
        Response response = given()
                .spec(requestSpecification)
        .when()
                .get("/1");

        response.then().statusCode(200);

        int productId = response.jsonPath().getInt("id");
        String productTitle = response.jsonPath().getString("title");
        float productPrice = response.jsonPath().getFloat("price");

        System.out.println("Product ID    : " + productId);
        System.out.println("Product Title : " + productTitle);
        System.out.println("Product Price : " + productPrice);

        org.testng.Assert.assertEquals(productId, 1);
        org.testng.Assert.assertEquals(productTitle, "Essence Mascara Lash Princess");
        org.testng.Assert.assertTrue(productPrice > 0);
    }

    @Test(description = "Verify API returns 404 for a product ID that does not exist")
    public void verifyInvalidProductId() {
        given()
                .spec(requestSpecification)
        .when()
                .get("/999999")
        .then()
                .statusCode(404);
    }
}
