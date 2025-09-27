Feature: Optimizing steps with scenario outline
Scenario Outline: Process Online Orders
Given the user submits an online order with the following details:
| Order ID         | <Order ID>         |
| Customer Name    | <Customer Name>    |
| Shipping Address | <Shipping Address> |
| Billing Address  | <Billing Address>  |
| Product Name     | <Product Name>     |
| Quantity         | <Quantity>         |
| Unit Price       | <Unit Price>       |
| Subtotal         | <Subtotal>         |
| Tax Rate         | <Tax Rate>         |
| Tax Amount       | <Tax Amount>       |
| Total Amount     | <Total Amount>     |
When the order is processed and an invoice is generated
Then the invoice should match the submitted order details

Examples:
| Order ID | Customer Name | Shipping Address         | Billing Address          | Product Name | Quantity | Unit Price | Subtotal | Tax Rate | Tax Amount | Total Amount |
| 12345    | John Doe      | 123 Main Street, Cityville | 123 Main Street, Cityville | Product A   | 2        | 25.00      | 50.00    | 5        | 2.50       | 52.50        |
