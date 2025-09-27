Feature: Optimizing steps with Scenario Outline for Shoe Orders

  Scenario Outline: Process Shoe Orders
    Given the user submits a shoe order with the following details:
      | Order ID         | <Order ID>         |
      | Customer Name    | <Customer Name>    |
      | Shipping Address | <Shipping Address> |
      | Billing Address  | <Billing Address>  |
      | Shoe Model       | <Shoe Model>       |
      | Quantity         | <Quantity>         |
      | Unit Price       | <Unit Price>       |
      | Subtotal         | <Subtotal>         |
      | Tax Rate         | <Tax Rate>         |
      | Tax Amount       | <Tax Amount>       |
      | Total Amount     | <Total Amount>     |
    When the user processes the shoe order and generates the invoice
    Then the invoice should match the submitted shoe order details

    Examples:
      | Order ID | Customer Name | Shipping Address           | Billing Address            | Shoe Model    | Quantity | Unit Price | Subtotal | Tax Rate | Tax Amount | Total Amount |
      | 54321    | Alice Smith   | 456 Oak Avenue, Townsville | 456 Oak Avenue, Townsville | Running Shoes | 3        | 60.00      | 180.00   | 5        | 9.00       | 189.00       |
