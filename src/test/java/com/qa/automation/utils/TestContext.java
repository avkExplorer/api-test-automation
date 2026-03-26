package com.qa.automation.utils;

import io.restassured.response.Response;
import java.util.HashMap;
import java.util.Map;

public class TestContext {

    private Response response;
    private String requestBody;
    private Map<String, Object> storedValues = new HashMap<>();

    public Response getResponse() {
        return response;
    }

    public void setResponse(Response response) {
        this.response = response;
    }

    public String getRequestBody() {
        return requestBody;
    }

    public void setRequestBody(String requestBody) {
        this.requestBody = requestBody;
    }

    public void storeValue(String key, Object value) {
        storedValues.put(key, value);
    }

    public Object getStoredValue(String key) {
        return storedValues.get(key);
    }

    public void reset() {
        response = null;
        requestBody = null;
        storedValues.clear();
    }
}
