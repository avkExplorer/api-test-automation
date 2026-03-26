package com.qa.automation.stepdefinitions.common;

import com.qa.automation.utils.TestContext;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;

import java.util.List;
import java.util.Map;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.junit.Assert.*;

public class CommonSteps {

    private final TestContext testContext;

    public CommonSteps(TestContext testContext) {
        this.testContext = testContext;
    }

    @Then("the response status code should be {int}")
    public void theResponseStatusCodeShouldBe(int expectedStatusCode) {
        Response response = testContext.getResponse();
        assertNotNull("Response should not be null", response);
        assertEquals("Status code mismatch", expectedStatusCode, response.getStatusCode());
    }

    @Then("the response should have {string} field equal to true")
    public void theResponseFieldShouldBeTrue(String field) {
        Response response = testContext.getResponse();
        boolean value = response.jsonPath().getBoolean(field);
        assertTrue("Expected '" + field + "' to be true", value);
    }

    @Then("the response should have {string} field equal to false")
    public void theResponseFieldShouldBeFalse(String field) {
        Response response = testContext.getResponse();
        boolean value = response.jsonPath().getBoolean(field);
        assertFalse("Expected '" + field + "' to be false", value);
    }

    @Then("the response message should be {string}")
    public void theResponseMessageShouldBe(String expectedMessage) {
        Response response = testContext.getResponse();
        String actualMessage = response.jsonPath().getString("message");
        assertEquals("Message mismatch", expectedMessage, actualMessage);
    }

    @Then("the response data should be a non-empty list")
    public void theResponseDataShouldBeNonEmptyList() {
        Response response = testContext.getResponse();
        List<?> data = response.jsonPath().getList("data");
        assertNotNull("Data should not be null", data);
        assertThat("Data list should not be empty", data.size(), greaterThan(0));
    }

    @Then("the response data list should have {int} items")
    public void theResponseDataListShouldHaveItems(int expectedCount) {
        Response response = testContext.getResponse();
        List<?> data = response.jsonPath().getList("data");
        assertNotNull("Data should not be null", data);
        assertEquals("Data list size mismatch", expectedCount, data.size());
    }
}
