package com.assessment.api;

import com.assessment.config.TestConfig;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class PostalCodeClient {
    public Response getLocation(String country, String postalCode) {
        return given()
                .baseUri(TestConfig.apiBaseUrl())
                .accept("application/json")
                .pathParam("country", country)
                .pathParam("postalCode", postalCode)
                .when()
                .get("/{country}/{postalCode}")
                .then()
                .extract().response();
    }
}
