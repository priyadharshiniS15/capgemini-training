Feature: Create Employee in NinzaHRM

Background:
  Given Base URI is set

Scenario Outline: Create multiple employees using POST
  When I send POST request to create employee with "<designation>" "<dob>" "<email>" "<empName>" <experience> "<mobileNo>" "<project>" "<role>" "<username>"
  Then I validate the response

Examples:
  | designation | dob        | email              | empName | experience | mobileNo   | project     | role      | username   |
  | Developer   | 10/05/2000 | priya1@gmail.com    | Hema1   | 2          | 9876543210 | Project_1   | SDET      | priya_user1 |
  | Tester      | 15/08/1999 | priya2@gmail.com    | Hema2   | 3          | 9123456780 | Project_2   | QA        | priya_user2 |
  | Manager     | 20/01/1995 | priya3@gmail.com    | Hema3   | 5          | 9988776655 | Project_3   | Lead      | priya_user3 |
  | Analyst     | 05/12/1998 | priya4@gmail.com    | Hema4   | 1          | 9090909090 | Project_4   | BA        | priya_user4 |