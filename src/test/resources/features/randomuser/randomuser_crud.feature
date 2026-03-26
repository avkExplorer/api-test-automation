@randomuser @randomuser-crud
Feature: Random User API - CRUD Operations
  As an API consumer
  I want to create, read, update, and delete user records
  So that I can manage user data

  Background:
    Given the Random User API is available

  # ──────────────────────────────────────────
  # CREATE
  # ──────────────────────────────────────────

  @smoke @positive
  Scenario: Create a new user manually
    When I create a user with:
      | gender | firstName | lastName | email              | phone        | city      | country       | nationality |
      | male   | John      | Doe      | john.doe@test.com  | 123-456-7890 | New York  | United States | US          |
    Then the response status code should be 201
    And the response should have "success" field equal to true
    And the user data should contain firstName "John"
    And the user data should contain lastName "Doe"
    And the user data should have a valid ID

  @positive
  Scenario: Create user and verify persistence
    When I create a user with:
      | gender | firstName | lastName | email              | phone        | city    | country | nationality |
      | female | Jane      | Smith    | jane.smith@test.com| 987-654-3210 | London  | UK      | GB          |
    Then the response status code should be 201
    And I store the user record ID
    When I retrieve the user by stored ID
    Then the response status code should be 200
    And the user data should contain firstName "Jane"
    And the user data should contain email "jane.smith@test.com"

  # ──────────────────────────────────────────
  # READ
  # ──────────────────────────────────────────

  @smoke @positive
  Scenario: Retrieve all stored users
    Given I create a user with:
      | gender | firstName | lastName | email             | phone        | city   | country | nationality |
      | male   | Bob       | Brown    | bob.brown@test.com| 555-111-2222 | Sydney | Australia | AU        |
    When I retrieve all stored users
    Then the response status code should be 200
    And the response should have "success" field equal to true
    And the response data should be a non-empty list

  @positive
  Scenario: Retrieve user by valid ID
    Given I create a user with:
      | gender | firstName | lastName | email                | phone        | city    | country | nationality |
      | female | Alice     | Wong     | alice.wong@test.com  | 555-333-4444 | Toronto | Canada  | CA          |
    And I store the user record ID
    When I retrieve the user by stored ID
    Then the response status code should be 200
    And the user data should contain firstName "Alice"
    And the user data should contain city "Toronto"

  @negative
  Scenario: Retrieve user by non-existent ID
    When I retrieve the user by ID 99999
    Then the response status code should be 404
    And the response should have "success" field equal to false

  @positive
  Scenario: Search users by country name
    Given I create a user with:
      | gender | firstName | lastName | email               | phone        | city   | country   | nationality |
      | male   | Carlos    | Garcia   | carlos.g@test.com   | 555-666-7777 | Madrid | Spain     | ES          |
    When I search users by country "Spain"
    Then the response status code should be 200
    And the response should have "success" field equal to true

  # ──────────────────────────────────────────
  # UPDATE
  # ──────────────────────────────────────────

  @smoke @positive
  Scenario: Update an existing user
    Given I create a user with:
      | gender | firstName | lastName | email                | phone        | city   | country       | nationality |
      | male   | Tom       | Wilson   | tom.wilson@test.com  | 555-888-9999 | Boston | United States | US          |
    And I store the user record ID
    When I update the user with stored ID with:
      | gender | firstName | lastName | email                   | phone        | city          | country       | nationality |
      | male   | Tom       | Wilson   | tom.wilson.new@test.com | 555-000-1111 | San Francisco | United States | US          |
    Then the response status code should be 200
    And the response should have "success" field equal to true
    And the user data should contain city "San Francisco"
    And the user data should contain email "tom.wilson.new@test.com"

  @negative
  Scenario: Update a non-existent user
    When I update the user with ID 99999 with:
      | gender | firstName | lastName | email             | phone        | city    | country | nationality |
      | male   | Ghost     | User     | ghost@test.com    | 000-000-0000 | Nowhere | Unknown | XX          |
    Then the response status code should be 404
    And the response should have "success" field equal to false

  # ──────────────────────────────────────────
  # DELETE
  # ──────────────────────────────────────────

  @smoke @positive
  Scenario: Delete an existing user
    Given I create a user with:
      | gender | firstName | lastName | email              | phone        | city    | country | nationality |
      | female | Sara      | Lee      | sara.lee@test.com  | 555-222-3333 | Seoul   | South Korea | KR      |
    And I store the user record ID
    When I delete the user with stored ID
    Then the response status code should be 200
    And the response should have "success" field equal to true

  @positive
  Scenario: Verify deleted user no longer exists
    Given I create a user with:
      | gender | firstName | lastName | email               | phone        | city  | country | nationality |
      | male   | Max       | Power    | max.power@test.com  | 555-444-5555 | Berlin| Germany | DE          |
    And I store the user record ID
    When I delete the user with stored ID
    Then the response status code should be 200
    When I retrieve the user by stored ID
    Then the response status code should be 404

  @negative
  Scenario: Delete a non-existent user
    When I delete the user with ID 99999
    Then the response status code should be 404
    And the response should have "success" field equal to false
