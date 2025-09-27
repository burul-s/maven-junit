@IGNORE
Feature: Custom watch movie feature
Steps to log in and access the movie library

  Scenario: Custom watch movie scenario
    Given the user opened the login page
    And the user is prompted to enter username in order to access the movie library
    When the user enters the correct username
    And the user clicks the login button
    Then the user should be redirected to the profile page
    And the user should see a list of movies available to watch
