package com.api.automation.base;

import com.api.automation.config.ApiConfig;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;

import static io.restassured.http.ContentType.JSON;

public class BaseTest {
    protected RequestSpecification requestSpecification;

    @BeforeClass(alwaysRun = true)
    public void setUp() {
        requestSpecification = new RequestSpecBuilder()
                .setBaseUri(ApiConfig.BASE_URI)
                .setBasePath(ApiConfig.PRODUCTS_ENDPOINT)
                .setAccept(JSON)
                .setContentType(JSON)
                .build();
    }
}
