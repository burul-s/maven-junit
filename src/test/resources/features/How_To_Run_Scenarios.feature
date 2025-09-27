@IGNORE
Feature: Transfer

  Scenario: Money Transfer with insufficient funds
    Given user with account number 4210 is registered
    And user with account number 4210 deposited $1000.00
    When user with account number 4210 transfers $1100.00
    Then user with account number 4210 should have $1000.00 in balance
    And user should see insufficient funds message

    # when the step is not highlighted it means it already has an implementation or step definition
@IGNORE
  Scenario: Money Transfer with sufficient funds
    Given user with account number 99923 is registered

@IGNORE
    Scenario: Demo String params
      Given user is on "qa4-chase.com"