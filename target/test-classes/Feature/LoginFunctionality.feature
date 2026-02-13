@login
Feature: To validate the login functionality

  @valid
  Scenario: Validate the login by using valid the credentials
    When user have to enter the valid username and valid password
    And User have to click the signin button

  @invalid
  Scenario: Validate the login by using valid username and invalid password credentials
    When user have to enter the valid username and invalid password
    And User have to click the signin button

  @invalid
  Scenario: Validate the login by using invalid username and invalid password credentials
    When user have to enter the invalid username and valid password
    And User have to click the signin button

  @invalid
  Scenario: Validate the login by using both valid username and password credentials
    When user have to enter the both username and password invalid
    And User have to click the signin button
