#Author PriyaDharshini

Feature: FakeRestAPI Activities CRUD Operations

  Background:
    Given Base URI is set for FakeRestAPI

  Scenario: Get All Activities
    When I send GET request to "/Activities"
    Then response status should be 200
    And response should be displayed

  Scenario: Get Activity By ID
    When I send GET request to "/Activities/3"
    Then response status should be 200
    And response should be displayed

  Scenario: Create Activity
    When I send POST request to "/Activities" with activity title "FakeAPI"
    Then response status should be 200
    And response should be displayed

  Scenario: Update Activity
    When I send PUT request to "/Activities/3" with activity title "UpdatedAPI"
    Then response status should be 200
    And response should be displayed

  Scenario: Delete Activity
    When I send DELETE request to "/Activities/5"
    Then response status should be 200
    And response should be displayed