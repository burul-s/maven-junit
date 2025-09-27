Feature: Employee information management with data table
  Scenario: Manage Employee Information
    Given a list of employee details with the following information:
      | Employee ID | First Name | Last Name | Department | Position          | Salary    |
      | 101         | John       | Smith     | Sales      | Sales Associate   | $60,000   |
      | 102         | Jane       | Doe       | HR         | HR Manager        | $80,000   |
      | 103         | David      | Johnson   | IT         | Software Engineer | $90,000   |
    When the user adds a new employee with the following details:
      | Employee ID | First Name | Last Name | Department | Position          | Salary    |
      | 104         | Emily      | Davis     | Marketing  | Marketing Analyst | $55,000   |
    And the user updates the salary of an existing employee with Employee ID 101 to $65,000.
    And the user removes the employee with Employee ID 102 from the records.
    Then the user should be able to view and confirm the updated employee details:
      | Employee ID | First Name | Last Name | Department | Position          | Salary    |
      | 101         | John       | Smith     | Sales      | Sales Associate   | $65,000   |
      | 103         | David      | Johnson   | IT         | Software Engineer | $90,000   |
      | 104         | Emily      | Davis     | Marketing  | Marketing Analyst | $55,000   |