#Author PriyaDharshini
Feature: Create Project in NinzaHRM

Scenario Outline: Create multiple projects using POST
  Given Base URI is set
  When I send POST request with "<createdBy>" "<projectName>" "<status>" <teamSize>
  Then I validate the response

Examples:
  | createdBy   | projectName     | status     | teamSize |
  | Prithibha   | traffic         | Ongoing    | 0        |
  | Prithibha   | Signal          | Completed  | 0        |
  | Prithibha   | hello           | Created    | 0        |
  | Prithibha   | s1              | Ongoing    | 0        |
  | Prithibha   | P5              | Completed  | 0        |