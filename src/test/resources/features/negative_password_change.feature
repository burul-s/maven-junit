@IGNORE
Feature: Negative password change attempt
  Users should not be able to change their password with invalid inputs.

  Scenario: Attempt to change password with incorrect current password
    Given the user is logged into their account
    And the user navigates to the password change section

    When the user enters an incorrect current password
    And enters a new password and confirms it

    Then the password should not be updated
    And an error message should be displayed
