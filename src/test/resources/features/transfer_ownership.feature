@IGNORE
Feature: Transfer ownership feature
  A user should be able to transfer ownership of an account to another person
  Scenario: Transfer ownership scenario
    Given the user with account ID 12345 exists
    And the account has a current owner
    When the user initiaes a transfer of ownership
    And selects a new owner for the account
    Then the ownership of the account should be successfully transferred
    And the current owner should see a succesfull message
    And the new owner should receive a confirmation letter
