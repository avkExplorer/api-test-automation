package com.qa.automation.stepdefinitions.weather;

import com.qa.automation.config.ConfigReader;
import com.qa.automation.utils.ApiHelper;
import com.qa.automation.utils.TestContext;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;

import java.util.List;
import java.util.Map;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.junit.Assert.*;

public class WeatherApiSteps {

    private final TestContext testContext;
    private final String baseUrl;

    public WeatherApiSteps(TestContext testContext) {
        this.testContext = testContext;
        this.baseUrl = ConfigReader.getWeatherBaseUrl();
    }

    // ──────────────────────────────────────────
    // GIVEN
    // ──────────────────────────────────────────

    @Given("the Weather API is available")
    public void theWeatherApiIsAvailable() {
        assertNotNull("Weather API base URL should not be null", baseUrl);
    }

    // ──────────────────────────────────────────
    // WHEN - FETCH (External API)
    // ──────────────────────────────────────────

    @When("I fetch weather data for city {string}")
    public void iFetchWeatherDataForCity(String city) {
        Response response = ApiHelper.get(baseUrl, "/api/weather/city/" + city);
        testContext.setResponse(response);
    }

    // ──────────────────────────────────────────
    // WHEN - CRUD
    // ──────────────────────────────────────────

    @When("I retrieve all weather records")
    public void iRetrieveAllWeatherRecords() {
        Response response = ApiHelper.get(baseUrl, "/api/weather");
        testContext.setResponse(response);
    }

    @When("I retrieve the weather record by ID {long}")
    public void iRetrieveWeatherRecordById(long id) {
        Response response = ApiHelper.get(baseUrl, "/api/weather/" + id);
        testContext.setResponse(response);
    }

    @When("I retrieve the weather record by stored ID")
    public void iRetrieveWeatherRecordByStoredId() {
        Long storedId = (Long) testContext.getStoredValue("weatherRecordId");
        assertNotNull("Stored weather record ID should not be null", storedId);
        Response response = ApiHelper.get(baseUrl, "/api/weather/" + storedId);
        testContext.setResponse(response);
    }

    @When("I create a weather record with:")
    @Given("I create a weather record with:")
    public void iCreateWeatherRecordWith(DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps().get(0);
        String body = buildWeatherJson(data);
        testContext.setRequestBody(body);
        Response response = ApiHelper.post(baseUrl, "/api/weather", body);
        testContext.setResponse(response);
    }

    @When("I update the weather record with stored ID with:")
    public void iUpdateWeatherRecordWithStoredIdWith(DataTable dataTable) {
        Long storedId = (Long) testContext.getStoredValue("weatherRecordId");
        assertNotNull("Stored weather record ID should not be null", storedId);
        Map<String, String> data = dataTable.asMaps().get(0);
        String body = buildWeatherJson(data);
        Response response = ApiHelper.put(baseUrl, "/api/weather/" + storedId, body);
        testContext.setResponse(response);
    }

    @When("I update the weather record with ID {long} with:")
    public void iUpdateWeatherRecordWithIdWith(long id, DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps().get(0);
        String body = buildWeatherJson(data);
        Response response = ApiHelper.put(baseUrl, "/api/weather/" + id, body);
        testContext.setResponse(response);
    }

    @When("I delete the weather record with stored ID")
    public void iDeleteWeatherRecordWithStoredId() {
        Long storedId = (Long) testContext.getStoredValue("weatherRecordId");
        assertNotNull("Stored weather record ID should not be null", storedId);
        Response response = ApiHelper.delete(baseUrl, "/api/weather/" + storedId);
        testContext.setResponse(response);
    }

    @When("I delete the weather record with ID {long}")
    public void iDeleteWeatherRecordWithId(long id) {
        Response response = ApiHelper.delete(baseUrl, "/api/weather/" + id);
        testContext.setResponse(response);
    }

    // ──────────────────────────────────────────
    // THEN - Assertions
    // ──────────────────────────────────────────

    @Then("I store the weather record ID")
    @Given("I store the weather record ID")
    public void iStoreTheWeatherRecordId() {
        Response response = testContext.getResponse();
        Long id = response.jsonPath().getLong("data.id");
        assertNotNull("Weather record ID should not be null", id);
        testContext.storeValue("weatherRecordId", id);
    }

    @Then("the weather data should contain city {string}")
    public void theWeatherDataShouldContainCity(String expectedCity) {
        Response response = testContext.getResponse();
        String actualCity = response.jsonPath().getString("data.city");
        assertEquals("City mismatch", expectedCity, actualCity);
    }

    @Then("the weather data should contain non-null fields:")
    public void theWeatherDataShouldContainNonNullFields(DataTable dataTable) {
        Response response = testContext.getResponse();
        List<String> fields = dataTable.column(0).subList(1, dataTable.column(0).size());
        for (String field : fields) {
            Object value = response.jsonPath().get("data." + field);
            assertNotNull("Field 'data." + field + "' should not be null", value);
        }
    }

    @Then("the weather data should have a valid ID")
    public void theWeatherDataShouldHaveValidId() {
        Response response = testContext.getResponse();
        Long id = response.jsonPath().getLong("data.id");
        assertNotNull("ID should not be null", id);
        assertThat("ID should be positive", id, greaterThan(0L));
    }

    @Then("the weather data should have temperature {double}")
    public void theWeatherDataShouldHaveTemperature(double expectedTemp) {
        Response response = testContext.getResponse();
        double actualTemp = response.jsonPath().getDouble("data.temperature");
        assertEquals("Temperature mismatch", expectedTemp, actualTemp, 0.01);
    }

    @Then("the weather data should have description {string}")
    public void theWeatherDataShouldHaveDescription(String expectedDesc) {
        Response response = testContext.getResponse();
        String actualDesc = response.jsonPath().getString("data.description");
        assertEquals("Description mismatch", expectedDesc, actualDesc);
    }

    // ──────────────────────────────────────────
    // HELPERS
    // ──────────────────────────────────────────

    private String buildWeatherJson(Map<String, String> data) {
        return String.format(
            "{\"city\":\"%s\",\"country\":\"%s\",\"temperature\":%s,\"humidity\":%s,\"description\":\"%s\",\"windSpeed\":%s}",
            data.get("city"),
            data.get("country"),
            data.get("temperature"),
            data.get("humidity"),
            data.get("description"),
            data.get("windSpeed")
        );
    }
}
