package com.assessment.api;

import io.restassured.response.Response;

public class ApiWorld {
    private Response response;
    private Response previousResponse;
    private String country;
    private String postalCode;

    public Response response() { return response; }
    public Response previousResponse() { return previousResponse; }
    public String country() { return country; }
    public String postalCode() { return postalCode; }

    public void record(String country, String postalCode, Response response) {
        this.country = country;
        this.postalCode = postalCode;
        this.previousResponse = this.response;
        this.response = response;
    }
}
