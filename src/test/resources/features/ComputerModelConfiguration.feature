Feature: Computer Model Configuration with Parameterized Steps
  Scenario: Configure Computer Model
    Given the need to configure a new computer model
    And the following details are provided:
      |Capacity           | 512 GB                  |
      |Color              | Silver                  |
      |Availability       | In Stock                |
      |Price              | $999.99                 |
      |Screen Dimension   | 15.6 inches             |
      |RAM                | 8 GB                    |
      |Processor          | Intel Core i7           |
      |Graphics Card      | NVIDIA GeForce RTX 3080 |
      |Operating System   | Windows 10              |
      |Warranty           | 2 years                 |
    Then a new computer model should be successfully configured with the provided details