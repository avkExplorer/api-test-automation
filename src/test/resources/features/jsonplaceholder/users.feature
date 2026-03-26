@jsonplaceholder @jsonplaceholder-users
Feature: JSONPlaceholder API - User Management
  As an API consumer
  I want to perform CRUD operations on users
  So that I can manage user data via the JSONPlaceholder proxy

  Background:
    Given the JSONPlaceholder API is available

  # ──────────────────────────────────────────
  # READ
  # ──────────────────────────────────────────

  @smoke @positive
  Scenario: Retrieve all users
    When I retrieve all users
    Then the response status code should be 200
    And the response should have "success" field equal to true
    And the response data should be a non-empty list

  @positive
  Scenario: Retrieve user by valid ID
    When I retrieve user with ID 1
    Then the response status code should be 200
    And the response should have "success" field equal to true
    And the user response should contain a non-null "name" field
    And the user response should contain a non-null "username" field
    And the user response should contain a non-null "email" field

  @negative
  Scenario: Retrieve user by non-existent ID
    When I retrieve user with ID 99999
    Then the response status code should be 404
    And the response should have "success" field equal to false

  # ──────────────────────────────────────────
  # CREATE
  # ──────────────────────────────────────────

  @smoke @positive
  Scenario: Create a new user
    When I create a JSONPlaceholder user with:
      | name        | username  | email              | phone        | website     |
      | Vijay Kumar | vijay_k   | vijay@example.com  | 9876543210   | vijay.dev   |
    Then the response status code should be 201
    And the response should have "success" field equal to true
    And the response message should be "User created successfully"
    And the user response should contain "name" equal to "Vijay Kumar"

  @positive
  Scenario: Create user with all fields populated
    When I create a JSONPlaceholder user with:
      | name         | username  | email               | phone         | website        |
      | Priya Sharma | priya_s   | priya@example.com   | 1234567890    | priya.io       |
    Then the response status code should be 201
    And the user response should contain "username" equal to "priya_s"
    And the user response should contain "email" equal to "priya@example.com"

  # ──────────────────────────────────────────
  # UPDATE
  # ──────────────────────────────────────────

  @smoke @positive
  Scenario: Update an existing user
    When I update JSONPlaceholder user with ID 1 with:
      | name           | username    | email                | phone      | website       |
      | Updated Name   | updated_usr | updated@example.com  | 1112223333 | updated.dev   |
    Then the response status code should be 200
    And the response should have "success" field equal to true
    And the user response should contain "name" equal to "Updated Name"

  @negative
  Scenario: Update a non-existent user
    When I update JSONPlaceholder user with ID 99999 with:
      | name    | username | email            | phone      | website   |
      | Ghost   | ghost    | ghost@test.com   | 0000000000 | ghost.io  |
    Then the response status code should be 404
    And the response should have "success" field equal to false

  # ──────────────────────────────────────────
  # DELETE
  # ──────────────────────────────────────────

  @smoke @positive
  Scenario: Delete an existing user
    When I delete JSONPlaceholder user with ID 1
    Then the response status code should be 200
    And the response should have "success" field equal to true

  @negative
  Scenario: Delete a non-existent user
    When I delete JSONPlaceholder user with ID 99999
    Then the response status code should be 200
    And the response should have "success" field equal to true
