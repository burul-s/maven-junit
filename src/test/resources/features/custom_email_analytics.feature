@IGNORE
Feature: Check email analytics
  A user wants to see email analytics after sending a campaign.

  Scenario: View analytics for a sent email campaign
    Given the user is on the email dashboard
    And the user has sent an email campaign

    When the user clicks on "View Analytics"

    Then the system should show the number of opened emails
    And the system should show the number of clicked links