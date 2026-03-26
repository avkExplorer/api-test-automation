@randomuser @randomuser-fetch
Feature: Random User API - Fetch Random Users
  As an API consumer
  I want to fetch random user profiles
  So that I can generate test user data

  Background:
    Given the Random User API is available

  @smoke @positive
  Scenario: Fetch a single random user
    When I fetch random users with count 1
    Then the response status code should be 200
    And the response should have "success" field equal to true
    And the response data should be a non-empty list
    And each user in the response should have non-null fields:
      | field       |
      | firstName   |
      | lastName    |
      | email       |
      | phone       |
      | city        |
      | country     |
      | nationality |

  @positive
  Scenario: Fetch multiple random users
    When I fetch random users with count 5
    Then the response status code should be 200
    And the response should have "success" field equal to true
    And the response data list should have 5 items

  @positive
  Scenario: Fetch random users with default count
    When I fetch random users without specifying count
    Then the response status code should be 200
    And the response should have "success" field equal to true
    And the response data should be a non-empty list

  @positive
  Scenario Outline: Fetch random users by nationality
    When I fetch random users by nationality "<nationality>"
    Then the response status code should be 200
    And the response should have "success" field equal to true
    And the response data should be a non-empty list

    Examples:
      | nationality |
      | US          |
      | IN          |
      | GB          |
      | AU          |
      | FR          |

  @positive
  Scenario: Fetched random users are persisted in storage
    When I fetch random users with count 3
    Then the response status code should be 200
    When I retrieve all stored users
    Then the response status code should be 200
    And the response data should be a non-empty list

  @positive
  Scenario: Search stored users by country
    Given I fetch random users by nationality "AU"
    And the response status code should be 200
    When I search users by country "Australia"
    Then the response status code should be 200
    And the response should have "success" field equal to true
