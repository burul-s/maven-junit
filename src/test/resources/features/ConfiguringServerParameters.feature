Feature: Configuring server parameters
  Scenario: Configure Server Parameters
    Given the server needs to be configured
    When the host is set to "example-server"
    And the following changes should be applied:
      |IP address         | 192.168.1.100               |
      |Server Name        | "Production Server"         |
      |Rules and Policies | "Firewall rules applied"    |
      |Access Control     | "authorized personnel only" |
      |Expiration Date    | "2023-12-31"                |
      |Responsible User   | "John Doe"                  |
      |Disk Space         | "500 GB"                    |
      |Server Status      | "Running"                   |
    Then the server should be successfully configured with the provided parameters