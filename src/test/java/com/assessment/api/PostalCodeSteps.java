package com.assessment.api;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.path.json.JsonPath;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class PostalCodeSteps {
    private final ApiWorld world = new ApiWorld();
    private final PostalCodeClient client = new PostalCodeClient();

    @When("I request locations for country {string} and postal code {string}")
    public void requestLocation(String country, String postalCode) {
        world.record(country, postalCode, client.getLocation(country, postalCode));
    }

    @And("I repeat the same location request")
    public void repeatRequest() {
        world.record(world.country(), world.postalCode(), client.getLocation(world.country(), world.postalCode()));
    }

    @Then("the API status code should be {int}")
    public void verifyStatus(int expected) {
        assertThat(world.response().statusCode()).as("HTTP status; body=%s", world.response().asString()).isEqualTo(expected);
    }

    @And("the response country should be {string}")
    public void verifyCountry(String expected) {
        assertThat(world.response().jsonPath().getString("country")).isEqualTo(expected);
    }

    @And("the response postal code should be {string}")
    public void verifyPostalCode(String expected) {
        assertThat(world.response().jsonPath().getString("'post code'")).isEqualToIgnoringCase(expected);
    }

    @And("the response should contain at least one complete place")
    public void verifyPlaces() {
        List<Map<String, Object>> places = world.response().jsonPath().getList("places");
        assertThat(places).isNotEmpty();
        for (Map<String, Object> place : places) {
            assertThat(place).containsKeys("place name", "longitude", "state", "state abbreviation", "latitude");
            assertThat(place.get("place name")).asString().isNotBlank();
            assertThat(Double.parseDouble(place.get("latitude").toString())).isBetween(-90.0, 90.0);
            assertThat(Double.parseDouble(place.get("longitude").toString())).isBetween(-180.0, 180.0);
        }
    }

    @And("the response time should be below {long} milliseconds")
    public void verifyResponseTime(long maximum) {
        assertThat(world.response().time()).isLessThan(maximum);
    }

    @Then("both successful responses should have the same location data")
    public void verifyConsistency() {
        assertThat(world.previousResponse()).isNotNull();
        assertThat(world.previousResponse().statusCode()).isEqualTo(200);
        assertThat(world.response().statusCode()).isEqualTo(200);
        JsonPath first = world.previousResponse().jsonPath();
        JsonPath second = world.response().jsonPath();
        assertThat(second.getString("country")).isEqualTo(first.getString("country"));
        assertThat(second.getString("'post code'")).isEqualTo(first.getString("'post code'"));
        assertThat(second.getList("places")).containsExactlyElementsOf(first.getList("places"));
    }
}
