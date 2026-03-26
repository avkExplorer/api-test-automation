@weather @weather-fetch
Feature: Weather API - Fetch Weather Data
  As an API consumer
  I want to fetch weather data for a given city
  So that I can get current weather information

  Background:
    Given the Weather API is available

  @smoke @positive
  Scenario: Fetch weather data for a valid city
    When I fetch weather data for city "London"
    Then the response status code should be 200
    And the response should have "success" field equal to true
    And the response message should be "Weather data fetched successfully"
    And the weather data should contain city "London"
    And the weather data should contain non-null fields:
      | field       |
      | country     |
      | temperature |
      | humidity    |
      | description |
      | windSpeed   |
      | timestamp   |

  @positive
  Scenario Outline: Fetch weather data for multiple valid cities
    When I fetch weather data for city "<city>"
    Then the response status code should be 200
    And the response should have "success" field equal to true
    And the weather data should contain city "<city>"

    Examples:
      | city      |
      | New York  |
      | Tokyo     |
      | Paris     |
      | Mumbai    |

  @negative
  Scenario: Fetch weather data for an invalid city
    When I fetch weather data for city "InvalidCityXYZ12345"
    Then the response status code should be 404
    And the response should have "success" field equal to false

  @positive
  Scenario: Fetched weather data is persisted in storage
    When I fetch weather data for city "Berlin"
    Then the response status code should be 200
    And I store the weather record ID
    When I retrieve the weather record by stored ID
    Then the response status code should be 200
    And the weather data should contain city "Berlin"
