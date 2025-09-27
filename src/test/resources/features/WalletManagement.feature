Feature: Wallet management with datatables
  Scenario: Manage Wallet
    Given a user navigates to the wallet page
    When the user makes the following purchases:
      | Item   | Price  |
      |--------|--------|
      | Item A | $10.00 |
      | Item B | $15.00 |
      | Item C | $20.00 |
    And there is insufficient funds in the wallet to complete the purchases
    Then the user should see an "Insufficient Funds" error message
    When the user tops up the wallet balance with the following amounts:
      |Account  | Amount  |
      |---------|---------|
      |Account A| $50.00  |
      |Account B| $25.00  |
      |Account C| $30.00  |
    And the user tries to make the purchases again
    Then the user should see a confirmation message for the successful purchases



  Scenario: Perform Chemical Reactions
    Given professor prepares to mix chemicals
    When the following chemical reactions are performed:
      | Chemical A | Chemical B | Chemical C | Chemical D |
      |------------|------------|------------|------------|
      | O2         | H2         | CH4        | H2O        |
      | HCl        | NaOH       | NaCl       | H2O + HCl  |
      | Na         | Cl2        | -          | NaCl       |
    Then result is obtained as the final product in each reaction
    And saved in the box to be carried out