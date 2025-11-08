package com.example.api.specs;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public class RequestSpec {

    private static final String BASE_URL = "https://reqres.in";
    private static final String API_KEY = "reqres-free-v1";
    public static RequestSpecification getRequestSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(BASE_URL)
                .addHeader("Content-Type", "application/json")
                .addHeader("x-api-key", API_KEY)
                .build();
    }
}
