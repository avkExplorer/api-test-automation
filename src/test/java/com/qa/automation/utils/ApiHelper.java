package com.qa.automation.utils;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ApiHelper {

    public static Response get(String baseUrl, String path) {
        return given(baseUrl)
                .when()
                .get(path)
                .then()
                .extract()
                .response();
    }

    public static Response getWithQueryParam(String baseUrl, String path, String paramName, Object paramValue) {
        return given(baseUrl)
                .queryParam(paramName, paramValue)
                .when()
                .get(path)
                .then()
                .extract()
                .response();
    }

    public static Response post(String baseUrl, String path, String body) {
        return given(baseUrl)
                .body(body)
                .when()
                .post(path)
                .then()
                .extract()
                .response();
    }

    public static Response put(String baseUrl, String path, String body) {
        return given(baseUrl)
                .body(body)
                .when()
                .put(path)
                .then()
                .extract()
                .response();
    }

    public static Response delete(String baseUrl, String path) {
        return given(baseUrl)
                .when()
                .delete(path)
                .then()
                .extract()
                .response();
    }

    private static RequestSpecification given(String baseUrl) {
        return RestAssured.given()
                .baseUri(baseUrl)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .log().ifValidationFails();
    }
}
