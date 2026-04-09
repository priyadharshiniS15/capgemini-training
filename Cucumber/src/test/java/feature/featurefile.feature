#Author PriyaDharshini
Feature: CRUD operations on petStore 

Scenario: Create Pet3
  Given Base URI is set for Petstore
  When I send request with pet id 101 and name "tommy"
  Then response status should be 200

Scenario: Get Pet
  Given Base URI is set for Petstore
  When I send GET request for pet id 101
  Then response status should be 200
  And response should be displayed

Scenario: Update Pet
  Given Base URI is set for Petstore
  When I send PUT request with pet id 102 and name "Tom"
  Then response status should be 200

Scenario: Delete Pet
  Given Base URI is set for Petstore
  When I send DELETE request for pet id 102
  Then response status should be 200