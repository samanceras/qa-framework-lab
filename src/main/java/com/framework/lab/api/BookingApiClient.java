package com.framework.lab.api;

import com.framework.lab.config.ConfigReader;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

import static io.restassured.RestAssured.given;

/** REST Assured client for the Restful Booker API. */
public class BookingApiClient {

    private final RequestSpecification spec = new RequestSpecBuilder()
            .setBaseUri(ConfigReader.getApiBaseUrl())
            .setContentType(ContentType.JSON)
            .setAccept("application/json")
            .addFilter(new AllureRestAssured())
            .build();

    public String createToken() {
        return given(spec)
                .body(Map.of("username", ConfigReader.get("api.username"),
                        "password", ConfigReader.get("api.password")))
                .post("/auth")
                .then().statusCode(200)
                .extract().path("token");
    }

    public Response createBooking(Map<String, Object> booking) {
        return given(spec).body(booking).post("/booking");
    }

    public Response getBooking(int id) {
        return given(spec).get("/booking/{id}", id);
    }

    public Response deleteBooking(int id, String token) {
        RequestSpecification request = given(spec);
        if (token != null) {
            request.cookie("token", token);
        }
        return request.delete("/booking/{id}", id);
    }
}
