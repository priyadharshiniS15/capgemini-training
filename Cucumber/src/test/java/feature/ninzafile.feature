#Author PriyaDharshini

Feature: NinzaHRM Project CRUD Operations


  Background:
    Given Base URI is set for NinzaHRM

  Scenario: Get All Projects
    When I send GET request to "/projects"
    Then response status should be 200
    And response should be displayed

  Scenario: Create Project
    When I send POST request to "/addProject" with project name "AirPollution13Controller"
    Then response status should be 201
    And response should be displayed
    
      Scenario: Update Project
    When I send PUT request to "/project/NH_PROJ_294" with project name "System"
    Then response status should be 200
    And response should be displayed

  Scenario: Delete Project
    When I send DELETE request to "/project/NH_PROJ_294"
    Then response status should be 204
    And response should be displayed

  