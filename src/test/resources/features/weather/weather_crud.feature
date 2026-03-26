@weather @weather-crud
Feature: Weather API - CRUD Operations
  As an API consumer
  I want to create, read, update, and delete weather records
  So that I can manage weather data manually

  Background:
    Given the Weather API is available

  # ──────────────────────────────────────────
  # CREATE
  # ──────────────────────────────────────────

  @smoke @positive
  Scenario: Create a new weather record
    When I create a weather record with:
      | city        | country | temperature | humidity | description    | windSpeed |
      | Los Angeles | US      | 25.5        | 40       | clear sky      | 3.1       |
    Then the response status code should be 201
    And the response should have "success" field equal to true
    And the response message should be "Weather data created successfully"
    And the weather data should contain city "Los Angeles"
    And the weather data should have a valid ID

  @positive
  Scenario: Create weather record and verify persistence
    When I create a weather record with:
      | city    | country | temperature | humidity | description | windSpeed |
      | Seattle | US      | 12.0        | 80       | rainy       | 6.5       |
    Then the response status code should be 201
    And I store the weather record ID
    When I retrieve the weather record by stored ID
    Then the response status code should be 200
    And the weather data should contain city "Seattle"
    And the weather data should have temperature 12.0

  # ──────────────────────────────────────────
  # READ
  # ──────────────────────────────────────────

  @smoke @positive
  Scenario: Retrieve all weather records
    Given I create a weather record with:
      | city   | country | temperature | humidity | description | windSpeed |
      | Denver | US      | 5.0         | 30       | snowy       | 8.0       |
    When I retrieve all weather records
    Then the response status code should be 200
    And the response should have "success" field equal to true
    And the response data should be a non-empty list

  @positive
  Scenario: Retrieve weather record by valid ID
    Given I create a weather record with:
      | city    | country | temperature | humidity | description | windSpeed |
      | Chicago | US      | 10.0        | 55       | windy       | 12.0      |
    And I store the weather record ID
    When I retrieve the weather record by stored ID
    Then the response status code should be 200
    And the weather data should contain city "Chicago"

  @negative
  Scenario: Retrieve weather record by non-existent ID
    When I retrieve the weather record by ID 99999
    Then the response status code should be 404
    And the response should have "success" field equal to false

  # ──────────────────────────────────────────
  # UPDATE
  # ──────────────────────────────────────────

  @smoke @positive
  Scenario: Update an existing weather record
    Given I create a weather record with:
      | city   | country | temperature | humidity | description    | windSpeed |
      | Dallas | US      | 30.0        | 45       | partly cloudy  | 4.0       |
    And I store the weather record ID
    When I update the weather record with stored ID with:
      | city   | country | temperature | humidity | description | windSpeed |
      | Dallas | US      | 35.0        | 38       | sunny       | 2.5       |
    Then the response status code should be 200
    And the response should have "success" field equal to true
    And the weather data should have temperature 35.0
    And the weather data should have description "sunny"

  @negative
  Scenario: Update a non-existent weather record
    When I update the weather record with ID 99999 with:
      | city    | country | temperature | humidity | description | windSpeed |
      | Unknown | XX      | 0.0         | 0        | unknown     | 0.0       |
    Then the response status code should be 404
    And the response should have "success" field equal to false

  # ──────────────────────────────────────────
  # DELETE
  # ──────────────────────────────────────────

  @smoke @positive
  Scenario: Delete an existing weather record
    Given I create a weather record with:
      | city   | country | temperature | humidity | description | windSpeed |
      | Boston | US      | 8.0         | 70       | cloudy      | 7.0       |
    And I store the weather record ID
    When I delete the weather record with stored ID
    Then the response status code should be 200
    And the response should have "success" field equal to true
    And the response message should be "Weather data deleted successfully"

  @positive
  Scenario: Verify deleted weather record no longer exists
    Given I create a weather record with:
      | city    | country | temperature | humidity | description | windSpeed |
      | Phoenix | US      | 40.0        | 10       | hot         | 1.0       |
    And I store the weather record ID
    When I delete the weather record with stored ID
    Then the response status code should be 200
    When I retrieve the weather record by stored ID
    Then the response status code should be 404

  @negative
  Scenario: Delete a non-existent weather record
    When I delete the weather record with ID 99999
    Then the response status code should be 404
    And the response should have "success" field equal to false
