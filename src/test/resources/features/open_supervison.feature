@IGNORE
Feature: Supervision of call center agents
  To ensure quality, supervisors need to monitor agents during active hours.

  Scenario: Open supervision for active call center team
    Given a team of agents is working in a call center
    And the team is assigned to the morning shift
    Given the agents are currently handling calls

    When the supervisor opens the supervision dashboard

    Then the supervisor should see real-time activity of the agents
