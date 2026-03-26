@jsonplaceholder @jsonplaceholder-comments
Feature: JSONPlaceholder API - Comment Management
  As an API consumer
  I want to perform CRUD operations on comments
  So that I can manage comment data via the JSONPlaceholder proxy

  Background:
    Given the JSONPlaceholder API is available

  # ──────────────────────────────────────────
  # READ
  # ──────────────────────────────────────────

  @smoke @positive
  Scenario: Retrieve all comments
    When I retrieve all comments
    Then the response status code should be 200
    And the response should have "success" field equal to true
    And the response data should be a non-empty list

  @positive
  Scenario: Retrieve comment by valid ID
    When I retrieve comment with ID 1
    Then the response status code should be 200
    And the response should have "success" field equal to true
    And the comment response should contain a non-null "name" field
    And the comment response should contain a non-null "email" field
    And the comment response should contain a non-null "body" field
    And the comment response should contain a non-null "postId" field

  @negative
  Scenario: Retrieve comment by non-existent ID
    When I retrieve comment with ID 99999
    Then the response status code should be 404
    And the response should have "success" field equal to false

  @positive
  Scenario: Retrieve comments by post ID
    When I retrieve comments for post ID 1
    Then the response status code should be 200
    And the response should have "success" field equal to true
    And the response data should be a non-empty list
    And all comments in the response should belong to post ID 1

  @positive
  Scenario Outline: Retrieve comments for multiple posts
    When I retrieve comments for post ID <postId>
    Then the response status code should be 200
    And the response should have "success" field equal to true

    Examples:
      | postId |
      | 1      |
      | 2      |
      | 5      |

  # ──────────────────────────────────────────
  # CREATE
  # ──────────────────────────────────────────

  @smoke @positive
  Scenario: Create a new comment
    When I create a comment with:
      | postId | name          | email              | body                          |
      | 1      | Test Comment  | tester@test.com    | This is a test comment body   |
    Then the response status code should be 201
    And the response should have "success" field equal to true
    And the response message should be "Comment created successfully"
    And the comment response should contain "name" equal to "Test Comment"

  @positive
  Scenario: Create comment on specific post
    When I create a comment with:
      | postId | name              | email                | body                        |
      | 10     | Comment on Post 10| commenter@test.com   | Commenting on post number 10|
    Then the response status code should be 201
    And the comment response should contain "postId" equal to 10

  # ──────────────────────────────────────────
  # UPDATE
  # ──────────────────────────────────────────

  @smoke @positive
  Scenario: Update an existing comment
    When I update comment with ID 1 with:
      | postId | name               | email               | body                   |
      | 1      | Updated Comment    | updated@test.com    | Updated comment body   |
    Then the response status code should be 200
    And the response should have "success" field equal to true
    And the comment response should contain "name" equal to "Updated Comment"

  @negative
  Scenario: Update a non-existent comment
    When I update comment with ID 99999 with:
      | postId | name          | email            | body          |
      | 1      | Ghost Comment | ghost@test.com   | Ghost body    |
    Then the response status code should be 404
    And the response should have "success" field equal to false

  # ──────────────────────────────────────────
  # DELETE
  # ──────────────────────────────────────────

  @smoke @positive
  Scenario: Delete an existing comment
    When I delete comment with ID 1
    Then the response status code should be 200
    And the response should have "success" field equal to true

  @negative
  Scenario: Delete a non-existent comment
    When I delete comment with ID 99999
    Then the response status code should be 200
    And the response should have "success" field equal to true
