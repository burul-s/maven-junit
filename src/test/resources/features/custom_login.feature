@IGNORE
Feature: Custom Login Feature
  As a registered user, I want to log into the system using my credentials.
@IGNORE
  Scenario: Custom Login Scenario
    Given the user navigated to the login page
    And the user is presented with the login form
    When the user enters the correct username and password
    And the user clicks the submit button
    Then the user should be redirected to the dashboard
    And a welcome message should be displayed