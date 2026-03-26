@jsonplaceholder @jsonplaceholder-posts
Feature: JSONPlaceholder API - Post Management
  As an API consumer
  I want to perform CRUD operations on posts
  So that I can manage blog post data via the JSONPlaceholder proxy

  Background:
    Given the JSONPlaceholder API is available

  # ──────────────────────────────────────────
  # READ
  # ──────────────────────────────────────────

  @smoke @positive
  Scenario: Retrieve all posts
    When I retrieve all posts
    Then the response status code should be 200
    And the response should have "success" field equal to true
    And the response data should be a non-empty list

  @positive
  Scenario: Retrieve post by valid ID
    When I retrieve post with ID 1
    Then the response status code should be 200
    And the response should have "success" field equal to true
    And the post response should contain a non-null "title" field
    And the post response should contain a non-null "body" field
    And the post response should contain a non-null "userId" field

  @negative
  Scenario: Retrieve post by non-existent ID
    When I retrieve post with ID 99999
    Then the response status code should be 404
    And the response should have "success" field equal to false

  @positive
  Scenario: Retrieve posts by user ID
    When I retrieve posts for user ID 1
    Then the response status code should be 200
    And the response should have "success" field equal to true
    And the response data should be a non-empty list
    And all posts in the response should belong to user ID 1

  @positive
  Scenario Outline: Retrieve posts for multiple users
    When I retrieve posts for user ID <userId>
    Then the response status code should be 200
    And the response should have "success" field equal to true

    Examples:
      | userId |
      | 1      |
      | 2      |
      | 3      |

  # ──────────────────────────────────────────
  # CREATE
  # ──────────────────────────────────────────

  @smoke @positive
  Scenario: Create a new post
    When I create a post with:
      | userId | title              | body                                    |
      | 1      | Test Post Title    | This is the body content of the test post |
    Then the response status code should be 201
    And the response should have "success" field equal to true
    And the response message should be "Post created successfully"
    And the post response should contain "title" equal to "Test Post Title"

  @positive
  Scenario: Create post with specific user ID
    When I create a post with:
      | userId | title                    | body                             |
      | 5      | Post by User 5           | Content written by user number 5 |
    Then the response status code should be 201
    And the post response should contain "userId" equal to 5

  # ──────────────────────────────────────────
  # UPDATE
  # ──────────────────────────────────────────

  @smoke @positive
  Scenario: Update an existing post
    When I update post with ID 1 with:
      | userId | title                | body                        |
      | 1      | Updated Post Title   | Updated body content        |
    Then the response status code should be 200
    And the response should have "success" field equal to true
    And the post response should contain "title" equal to "Updated Post Title"

  @negative
  Scenario: Update a non-existent post
    When I update post with ID 99999 with:
      | userId | title       | body          |
      | 1      | Ghost Post  | Ghost content |
    Then the response status code should be 404
    And the response should have "success" field equal to false

  # ──────────────────────────────────────────
  # DELETE
  # ──────────────────────────────────────────

  @smoke @positive
  Scenario: Delete an existing post
    When I delete post with ID 1
    Then the response status code should be 200
    And the response should have "success" field equal to true

  @negative
  Scenario: Delete a non-existent post
    When I delete post with ID 99999
    Then the response status code should be 200
    And the response should have "success" field equal to true
