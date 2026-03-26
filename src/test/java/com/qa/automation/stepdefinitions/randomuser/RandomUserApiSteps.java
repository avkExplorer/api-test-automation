package com.qa.automation.stepdefinitions.randomuser;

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

public class RandomUserApiSteps {

    private final TestContext testContext;
    private final String baseUrl;

    public RandomUserApiSteps(TestContext testContext) {
        this.testContext = testContext;
        this.baseUrl = ConfigReader.getRandomUserBaseUrl();
    }

    // ──────────────────────────────────────────
    // GIVEN
    // ──────────────────────────────────────────

    @Given("the Random User API is available")
    public void theRandomUserApiIsAvailable() {
        assertNotNull("Random User API base URL should not be null", baseUrl);
    }

    // ──────────────────────────────────────────
    // WHEN - FETCH (External API)
    // ──────────────────────────────────────────

    @When("I fetch random users with count {int}")
    public void iFetchRandomUsersWithCount(int count) {
        Response response = ApiHelper.getWithQueryParam(baseUrl, "/api/users/random", "count", count);
        testContext.setResponse(response);
    }

    @When("I fetch random users without specifying count")
    public void iFetchRandomUsersWithoutSpecifyingCount() {
        Response response = ApiHelper.get(baseUrl, "/api/users/random");
        testContext.setResponse(response);
    }

    @When("I fetch random users by nationality {string}")
    @Given("I fetch random users by nationality {string}")
    public void iFetchRandomUsersByNationality(String nationality) {
        Response response = ApiHelper.get(baseUrl, "/api/users/random/nationality/" + nationality);
        testContext.setResponse(response);
    }

    // ──────────────────────────────────────────
    // WHEN - CRUD
    // ──────────────────────────────────────────

    @When("I retrieve all stored users")
    public void iRetrieveAllStoredUsers() {
        Response response = ApiHelper.get(baseUrl, "/api/users");
        testContext.setResponse(response);
    }

    @When("I retrieve the user by stored ID")
    public void iRetrieveUserByStoredId() {
        Long storedId = (Long) testContext.getStoredValue("userRecordId");
        assertNotNull("Stored user record ID should not be null", storedId);
        Response response = ApiHelper.get(baseUrl, "/api/users/" + storedId);
        testContext.setResponse(response);
    }

    @When("I retrieve the user by ID {long}")
    public void iRetrieveUserById(long id) {
        Response response = ApiHelper.get(baseUrl, "/api/users/" + id);
        testContext.setResponse(response);
    }

    @When("I search users by country {string}")
    public void iSearchUsersByCountry(String country) {
        Response response = ApiHelper.getWithQueryParam(baseUrl, "/api/users/search", "country", country);
        testContext.setResponse(response);
    }

    @When("I create a user with:")
    @Given("I create a user with:")
    public void iCreateUserWith(DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps().get(0);
        String body = buildUserJson(data);
        testContext.setRequestBody(body);
        Response response = ApiHelper.post(baseUrl, "/api/users", body);
        testContext.setResponse(response);
    }

    @When("I update the user with stored ID with:")
    public void iUpdateUserWithStoredIdWith(DataTable dataTable) {
        Long storedId = (Long) testContext.getStoredValue("userRecordId");
        assertNotNull("Stored user record ID should not be null", storedId);
        Map<String, String> data = dataTable.asMaps().get(0);
        String body = buildUserJson(data);
        Response response = ApiHelper.put(baseUrl, "/api/users/" + storedId, body);
        testContext.setResponse(response);
    }

    @When("I update the user with ID {long} with:")
    public void iUpdateUserWithIdWith(long id, DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps().get(0);
        String body = buildUserJson(data);
        Response response = ApiHelper.put(baseUrl, "/api/users/" + id, body);
        testContext.setResponse(response);
    }

    @When("I delete the user with stored ID")
    public void iDeleteUserWithStoredId() {
        Long storedId = (Long) testContext.getStoredValue("userRecordId");
        assertNotNull("Stored user record ID should not be null", storedId);
        Response response = ApiHelper.delete(baseUrl, "/api/users/" + storedId);
        testContext.setResponse(response);
    }

    @When("I delete the user with ID {long}")
    public void iDeleteUserWithId(long id) {
        Response response = ApiHelper.delete(baseUrl, "/api/users/" + id);
        testContext.setResponse(response);
    }

    // ──────────────────────────────────────────
    // THEN - Assertions
    // ──────────────────────────────────────────

    @Then("I store the user record ID")
    @Given("I store the user record ID")
    public void iStoreTheUserRecordId() {
        Response response = testContext.getResponse();
        Long id = response.jsonPath().getLong("data.id");
        assertNotNull("User record ID should not be null", id);
        testContext.storeValue("userRecordId", id);
    }

    @Then("each user in the response should have non-null fields:")
    public void eachUserShouldHaveNonNullFields(DataTable dataTable) {
        Response response = testContext.getResponse();
        List<String> fields = dataTable.column(0).subList(1, dataTable.column(0).size());
        List<Map<String, Object>> users = response.jsonPath().getList("data");
        assertNotNull("Users list should not be null", users);
        assertThat("Users list should not be empty", users.size(), greaterThan(0));
        for (Map<String, Object> user : users) {
            for (String field : fields) {
                assertNotNull("Field '" + field + "' should not be null in user", user.get(field));
            }
        }
    }

    @Then("the user data should contain firstName {string}")
    public void theUserDataShouldContainFirstName(String expected) {
        Response response = testContext.getResponse();
        String actual = response.jsonPath().getString("data.firstName");
        assertEquals("firstName mismatch", expected, actual);
    }

    @Then("the user data should contain lastName {string}")
    public void theUserDataShouldContainLastName(String expected) {
        Response response = testContext.getResponse();
        String actual = response.jsonPath().getString("data.lastName");
        assertEquals("lastName mismatch", expected, actual);
    }

    @Then("the user data should contain email {string}")
    public void theUserDataShouldContainEmail(String expected) {
        Response response = testContext.getResponse();
        String actual = response.jsonPath().getString("data.email");
        assertEquals("email mismatch", expected, actual);
    }

    @Then("the user data should contain city {string}")
    public void theUserDataShouldContainCity(String expected) {
        Response response = testContext.getResponse();
        String actual = response.jsonPath().getString("data.city");
        assertEquals("city mismatch", expected, actual);
    }

    @Then("the user data should have a valid ID")
    public void theUserDataShouldHaveValidId() {
        Response response = testContext.getResponse();
        Long id = response.jsonPath().getLong("data.id");
        assertNotNull("ID should not be null", id);
        assertThat("ID should be positive", id, greaterThan(0L));
    }

    // ──────────────────────────────────────────
    // HELPERS
    // ──────────────────────────────────────────

    private String buildUserJson(Map<String, String> data) {
        return String.format(
            "{\"gender\":\"%s\",\"firstName\":\"%s\",\"lastName\":\"%s\",\"email\":\"%s\",\"phone\":\"%s\",\"city\":\"%s\",\"country\":\"%s\",\"nationality\":\"%s\"}",
            data.get("gender"),
            data.get("firstName"),
            data.get("lastName"),
            data.get("email"),
            data.get("phone"),
            data.get("city"),
            data.get("country"),
            data.get("nationality")
        );
    }
}
