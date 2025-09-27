Feature: Client Generator with Parameterized Steps
  Scenario: Generate client
    Given the need to generate new client
    And the following parameters are provided:
    |Parameter         |  Value              |
    |Address           |  123 Main Street    |
    |Name              |  John Smith         |
    |Plan              |  Premium            |
    |Last Billing date |  2023-01-15         |
    |Delivery          |  Enabled            |
    |Phone Number      |  +1 (123) 456-7890  |
    |Email             |  john@example.com   |
    |Payment Method    |  Credit Card        |
    Then a new client should be successfully generated with the provided details