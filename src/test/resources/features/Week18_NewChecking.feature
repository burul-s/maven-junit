Feature: Creating a new checking account

  Scenario: Create a standard individual checking account
    Given the user is on the dbank home page
    And the user logged in as "bkapar@gmail.com" "B1234567890b"
    And the user clicks on the checking button
    And the user clicks on new checking button

    When the user selects "Standard Checking" account type
    And the user selects "Individual" Account Ownership

    And the user names the account "B Kapar Second Checking"
    And the user makes an initial deposit of $100000.00
    And the user clicks on submit
    Then the user should see the green "Successfully created new Standard Checking account named B Kapar Second Checking" message
    And the user should see newly added account card
      | accountName             | accountType       | ownership  | accountNumber | interestRate | balance      |
      | B Kapar Second Checking | Standard Checking | Individual | 86131037      | 0.0%         | 100000.00 |

    And the user should see the following transactions
      | date       | category | description       | amount       | balance      |
      | 2025-09-25 | Income   | 845342110 (DPT) - | $1,000,000.00 | 100000.00 |

