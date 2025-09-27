#--> is a comment line
  # Gherkin has it is specific syntax that we need to follow
  # hashtag is a comment
  # first keyword in a feature should be Feature:
  # Feature is a title of this Feature file
  # a Feature file -> is like one test class
  # one Feature file will consist af all test cases related to one particular functionality

@IGNORE
Feature: customer login feature
  # we also have an ability to add more explanation about this Feature file
  #Here we wold write the extra details about the Feature
  #Here we wold write the extra details about the Feature
  #Here we wold write the extra details about the Feature

 # Scenario is like one test case
@IGNORE
  Scenario: customer login scenario

    # Given --> is used to define pre conditional steps
    # Given sentences should be in past tense
    Given Bank account 1 exists with $1000 balance

    # When --> is used to define action steps. This is where we actually
    # call the functionality that we are testing (present tense)
    When Bank account 1 deposits $100 dollars

    # Then --> is used for validations and assertions (use should words, should've and should be)
    Then Bank account 1 should have $1100 dollars in balance


@IGNORE
    Scenario: Money Transfer with enough balance
      Given User with account number 123456 is registered
      # And --> is a keyword that helps you avoid repeating the same words
      And user with account number 123345 deposited $500
      When user with account number 123456 transfers $300 dollars
      And user with account number 123456 transfers $200
      Then user with account number 123456 should have $0 in balance

