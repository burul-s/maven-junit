Feature: Email Address Change Steps
  Scenario: Email address change multiple times
    Given the user is logged in
    And the user is on the account setting page
    When the user makes the following changes:
    |Existing Email     |    Updated Email  |
    |                   |   user1@email.com |
    |user1@email.com    |   user2@email.com |
    |user2@email.com    |   user3@email.com |
    |user3@email.com    |   user4@email.com |

