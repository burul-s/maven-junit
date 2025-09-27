@IGNORE
Feature: Banking Operations

  Scenario: Transfer funds from USD to EUR account
    Given a bank account with account number "A-12345" and balance "$1000" is USD
    And a bank account with account number "B-67890" and balance "€800" in USD
    When i transfer $300 from account "A-12345" to account "B-67890" in USD
    Then the account balance for account "A-12345" should be "$700"
    And the account balance for account "B-67890" should be "$1100"


  Scenario: Transfer funds from EUR to GBP account
    Given a bank account with account number "B-67890" and balance "€800" in EUR
    And a bank account with account number "C-24680" and balance "£500" in GBP
    When I transfer €200 from account "B-67890" to account "C-24680" in GBP
    Then the account balance for account "B-67890" should be "€600"
    And the account balance for account "C-24680" should be "£700"


  Scenario: Transfer funds from GBP to USD account
    Given a bank account with account number "C-24680" and balance "£500" in GBP
    And a bank account with account number "A-12345" and balance "$1000" in USD
    When I transfer £100 from account "C-24680" to account "A-12345" in USD
    Then the account balance for account "C-24680" should be "£400"
    And the account balance for account "A-12345" should be "$700"


    # Data Tables

  Scenario: Transfer funds between different currency accounts
    Given the following bank accounts with their respective balances:
      | Account Number | Currency | Balance |
      | A-12345        | USD      | $1000   |
      | B-67890        | EUR      | €800    |
      | C-24680        | GBP      | £500    |
    When I transfer the following amounts between accounts:
      | From Account | To Account | Transfer Amount | Transfer Currency |
      | A-12345      | B-67890    | $300            | EUR               |
      | B-67890      | C-24680    | €200            | GBP               |
      | C-24680      | A-12345    | £100            | USD               |
    Then the account balances should be updated as follows:
      | Account Number | Currency | New Balance |
      | A-12345        | USD      | $600        |
      | B-67890        | EUR      | €1000       |
      | C-24680        | GBP      | £700        |


  Scenario: Process Orders
    Given the following orders exists
      | Order ID | Product | Quantity |
      | 101      | Apple   | 5        |
      | 102      | Banana  | 3        |
      | 103      | Orange  | 2        |
      #list.get(0).get(key)
      #list.get(0).get("Product") --> will get Apple
      #list.get(2).get("Product") --> will get Orange
      #list.get(1).get("Product") --> will get(



  #Compare Cars feature
  Scenario: Compare Cars Based on Characteristics
    Given a list of cars with their characteristics:
      | Car           | Manufacturer | Type       | Fuel Type | Engine Size (L) | Horsepower | Price ($) |
      | Toyota Camry  | Toyota       | Sedan      | Gasoline  | 2.5             | 203        | 25000     |
      | Honda Civic   | Honda        | Sedan      | Gasoline  | 2.0             | 158        | 22000     |
      | Ford Mustang  | Ford         | Sports Car | Gasoline  | 5.0             | 450        | 45000     |
      | Tesla Model 3 | Tesla        | Electric   | Electric  | N/A             | 283        | 40000     |



    #Smartphone Comparison With Datatables
  Scenario: Compare Smartphones Based on Characteristics
    Given a list of smartphones with their characteristics:
      | Smartphone          | Manufacturer   | Operating System   | Display Size (inches)    | RAM (GB)   | Storage (GB)   | Price ($)   |
      | ------------------- | -------------- | ------------------ | ------------------------ | ---------- | -------------- | ----------- |
      | iPhone 13           | Apple          | iOS                | 6.1                      | 6          | 128            | 799         |
      | Samsung Galaxy S21  | Samsung        | Android            | 6.2                      | 8          | 256            | 899         |
      | Google Pixel 6      | Google         | Android            | 6.4                      | 8          | 128            | 699         |
      | OnePlus 9 Pro       | OnePlus        | Android            | 6.7                      | 12         | 256            | 799         |
    When the user compares the smartphones based on the following characteristics:
      | Operating System      |
      | Display Size (inches) |
      | RAM (GB)              |
      | Storage (GB)          |
      | Price ($)             |
    Then the user should be able to make comparisons between the smartphones and determine which smartphone has:
      | The latest operating system  |
      | The largest display size     |
      | The most RAM                 |
      | The highest storage capacity |
      | The lowest price             |



    #process orders2 , step defs in DataTableDemo
  Scenario: Process Orders 2
    Given the following orders exist in the db:
      | orderID | product     | quantity |
      | 101     | Watermelon  | 5        |
      | 102     | Blueberries | 3        |
      | 103     | Strawberry  | 2        |
      #list.get(0).get(key)
      #list.get(0).get("Product") --> will get Apple
      #list.get(2).get("Product") --> will get Orange
      #list.get(1).get("Product") --> will get(
