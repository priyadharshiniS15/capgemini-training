#Author PriyaDharshini
Feature: Create Project in NinzaHRM

Scenario Outline: Create multiple projects using POST
  Given Base URI is set
  When I send POST request with "<createdBy>" "<projectName>" "<status>" <teamSize>
  Then I validate the response
Examples:
  | createdBy    | projectName   | status     | teamSize |
  | Priya        | Project_1     | Ongoing    | 0        |
  | Priya        | Project_2     | Completed  | 0        |
  | Priya        | Project_3     | Created    | 0        |
  | Priya        | Project_4     | Ongoing    | 0        |
  | Priya        | Project_5     | Completed  | 0        |