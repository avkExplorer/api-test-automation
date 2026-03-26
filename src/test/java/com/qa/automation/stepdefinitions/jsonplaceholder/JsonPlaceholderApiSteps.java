package com.qa.automation.stepdefinitions.jsonplaceholder;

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

public class JsonPlaceholderApiSteps {

    private final TestContext testContext;
    private final String baseUrl;

    public JsonPlaceholderApiSteps(TestContext testContext) {
        this.testContext = testContext;
        this.baseUrl = ConfigReader.getJsonPlaceholderBaseUrl();
    }

    // ──────────────────────────────────────────
    // GIVEN
    // ──────────────────────────────────────────

    @Given("the JSONPlaceholder API is available")
    public void theJsonPlaceholderApiIsAvailable() {
        assertNotNull("JSONPlaceholder API base URL should not be null", baseUrl);
    }

    // ──────────────────────────────────────────
    // WHEN - USERS
    // ──────────────────────────────────────────

    @When("I retrieve all users")
    public void iRetrieveAllUsers() {
        Response response = ApiHelper.get(baseUrl, "/api/users");
        testContext.setResponse(response);
    }

    @When("I retrieve user with ID {long}")
    public void iRetrieveUserWithId(long id) {
        Response response = ApiHelper.get(baseUrl, "/api/users/" + id);
        testContext.setResponse(response);
    }

    @When("I create a JSONPlaceholder user with:")
    public void iCreateJSONPlaceholderUserWith(DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps().get(0);
        String body = buildUserJson(data);
        testContext.setRequestBody(body);
        Response response = ApiHelper.post(baseUrl, "/api/users", body);
        testContext.setResponse(response);
    }

    @When("I update JSONPlaceholder user with ID {long} with:")
    public void iUpdateJSONPlaceholderUserWithIdWith(long id, DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps().get(0);
        String body = buildUserJson(data);
        Response response = ApiHelper.put(baseUrl, "/api/users/" + id, body);
        testContext.setResponse(response);
    }

    @When("I delete JSONPlaceholder user with ID {long}")
    public void iDeleteJSONPlaceholderUserWithId(long id) {
        Response response = ApiHelper.delete(baseUrl, "/api/users/" + id);
        testContext.setResponse(response);
    }

    // ──────────────────────────────────────────
    // WHEN - POSTS
    // ──────────────────────────────────────────

    @When("I retrieve all posts")
    public void iRetrieveAllPosts() {
        Response response = ApiHelper.get(baseUrl, "/api/posts");
        testContext.setResponse(response);
    }

    @When("I retrieve post with ID {long}")
    public void iRetrievePostWithId(long id) {
        Response response = ApiHelper.get(baseUrl, "/api/posts/" + id);
        testContext.setResponse(response);
    }

    @When("I retrieve posts for user ID {long}")
    public void iRetrievePostsForUserId(long userId) {
        Response response = ApiHelper.get(baseUrl, "/api/posts/user/" + userId);
        testContext.setResponse(response);
    }

    @When("I create a post with:")
    public void iCreatePostWith(DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps().get(0);
        String body = buildPostJson(data);
        testContext.setRequestBody(body);
        Response response = ApiHelper.post(baseUrl, "/api/posts", body);
        testContext.setResponse(response);
    }

    @When("I update post with ID {long} with:")
    public void iUpdatePostWithIdWith(long id, DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps().get(0);
        String body = buildPostJson(data);
        Response response = ApiHelper.put(baseUrl, "/api/posts/" + id, body);
        testContext.setResponse(response);
    }

    @When("I delete post with ID {long}")
    public void iDeletePostWithId(long id) {
        Response response = ApiHelper.delete(baseUrl, "/api/posts/" + id);
        testContext.setResponse(response);
    }

    // ──────────────────────────────────────────
    // WHEN - COMMENTS
    // ──────────────────────────────────────────

    @When("I retrieve all comments")
    public void iRetrieveAllComments() {
        Response response = ApiHelper.get(baseUrl, "/api/comments");
        testContext.setResponse(response);
    }

    @When("I retrieve comment with ID {long}")
    public void iRetrieveCommentWithId(long id) {
        Response response = ApiHelper.get(baseUrl, "/api/comments/" + id);
        testContext.setResponse(response);
    }

    @When("I retrieve comments for post ID {long}")
    public void iRetrieveCommentsForPostId(long postId) {
        Response response = ApiHelper.get(baseUrl, "/api/comments/post/" + postId);
        testContext.setResponse(response);
    }

    @When("I create a comment with:")
    public void iCreateCommentWith(DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps().get(0);
        String body = buildCommentJson(data);
        testContext.setRequestBody(body);
        Response response = ApiHelper.post(baseUrl, "/api/comments", body);
        testContext.setResponse(response);
    }

    @When("I update comment with ID {long} with:")
    public void iUpdateCommentWithIdWith(long id, DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps().get(0);
        String body = buildCommentJson(data);
        Response response = ApiHelper.put(baseUrl, "/api/comments/" + id, body);
        testContext.setResponse(response);
    }

    @When("I delete comment with ID {long}")
    public void iDeleteCommentWithId(long id) {
        Response response = ApiHelper.delete(baseUrl, "/api/comments/" + id);
        testContext.setResponse(response);
    }

    // ──────────────────────────────────────────
    // THEN - USER Assertions
    // ──────────────────────────────────────────

    @Then("the user response should contain a non-null {string} field")
    public void theUserResponseShouldContainNonNullField(String field) {
        Response response = testContext.getResponse();
        Object value = response.jsonPath().get("data." + field);
        assertNotNull("Field 'data." + field + "' should not be null", value);
    }

    @Then("the user response should contain {string} equal to {string}")
    public void theUserResponseShouldContainFieldEqualTo(String field, String expected) {
        Response response = testContext.getResponse();
        String actual = response.jsonPath().getString("data." + field);
        assertEquals(field + " mismatch", expected, actual);
    }

    // ──────────────────────────────────────────
    // THEN - POST Assertions
    // ──────────────────────────────────────────

    @Then("the post response should contain a non-null {string} field")
    public void thePostResponseShouldContainNonNullField(String field) {
        Response response = testContext.getResponse();
        Object value = response.jsonPath().get("data." + field);
        assertNotNull("Field 'data." + field + "' should not be null", value);
    }

    @Then("the post response should contain {string} equal to {string}")
    public void thePostResponseShouldContainFieldEqualToString(String field, String expected) {
        Response response = testContext.getResponse();
        String actual = response.jsonPath().getString("data." + field);
        assertEquals(field + " mismatch", expected, actual);
    }

    @Then("the post response should contain {string} equal to {long}")
    public void thePostResponseShouldContainFieldEqualToLong(String field, long expected) {
        Response response = testContext.getResponse();
        long actual = response.jsonPath().getLong("data." + field);
        assertEquals(field + " mismatch", expected, actual);
    }

    @Then("all posts in the response should belong to user ID {long}")
    public void allPostsShouldBelongToUserId(long userId) {
        Response response = testContext.getResponse();
        List<Map<String, Object>> posts = response.jsonPath().getList("data");
        assertNotNull("Posts list should not be null", posts);
        for (Map<String, Object> post : posts) {
            assertEquals("userId mismatch in post", (int) userId, ((Number) post.get("userId")).intValue());
        }
    }

    // ──────────────────────────────────────────
    // THEN - COMMENT Assertions
    // ──────────────────────────────────────────

    @Then("the comment response should contain a non-null {string} field")
    public void theCommentResponseShouldContainNonNullField(String field) {
        Response response = testContext.getResponse();
        Object value = response.jsonPath().get("data." + field);
        assertNotNull("Field 'data." + field + "' should not be null", value);
    }

    @Then("the comment response should contain {string} equal to {string}")
    public void theCommentResponseShouldContainFieldEqualToString(String field, String expected) {
        Response response = testContext.getResponse();
        String actual = response.jsonPath().getString("data." + field);
        assertEquals(field + " mismatch", expected, actual);
    }

    @Then("the comment response should contain {string} equal to {long}")
    public void theCommentResponseShouldContainFieldEqualToLong(String field, long expected) {
        Response response = testContext.getResponse();
        long actual = response.jsonPath().getLong("data." + field);
        assertEquals(field + " mismatch", expected, actual);
    }

    @Then("all comments in the response should belong to post ID {long}")
    public void allCommentsShouldBelongToPostId(long postId) {
        Response response = testContext.getResponse();
        List<Map<String, Object>> comments = response.jsonPath().getList("data");
        assertNotNull("Comments list should not be null", comments);
        for (Map<String, Object> comment : comments) {
            assertEquals("postId mismatch in comment", (int) postId, ((Number) comment.get("postId")).intValue());
        }
    }

    // ──────────────────────────────────────────
    // HELPERS
    // ──────────────────────────────────────────

    private String buildUserJson(Map<String, String> data) {
        return String.format(
            "{\"name\":\"%s\",\"username\":\"%s\",\"email\":\"%s\",\"phone\":\"%s\",\"website\":\"%s\"}",
            data.get("name"),
            data.get("username"),
            data.get("email"),
            data.get("phone"),
            data.get("website")
        );
    }

    private String buildPostJson(Map<String, String> data) {
        return String.format(
            "{\"userId\":%s,\"title\":\"%s\",\"body\":\"%s\"}",
            data.get("userId"),
            data.get("title"),
            data.get("body")
        );
    }

    private String buildCommentJson(Map<String, String> data) {
        return String.format(
            "{\"postId\":%s,\"name\":\"%s\",\"email\":\"%s\",\"body\":\"%s\"}",
            data.get("postId"),
            data.get("name"),
            data.get("email"),
            data.get("body")
        );
    }
}
