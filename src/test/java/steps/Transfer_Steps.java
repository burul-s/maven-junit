package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Transfer_Steps {
    @Given("user with account number {int} is registered")
    public void user_with_account_number_is_registered(Integer int1) {
        System.out.println("My first Given step. What a ride with Wedevx");
        System.out.println("Print out account number " + int1);
    }

    @Given("user with account number {int} deposited ${double}")
    public void user_with_account_number_deposited_$(Integer accountNum, double depositAmount) {
        System.out.println("Second Given ");
        System.out.println("Printing out account number " + accountNum);
        System.out.println("Printing out deposit amount " + depositAmount);

    }
    @When("user with account number {int} transfers ${double}")
    public void user_with_account_number_transfers_$(Integer accountNum, double transferAmount) {
        System.out.println("Printing out the account number " + accountNum);
        System.out.println("Printing out transfer amount " + transferAmount);

    }
    @Then("user with account number {int} should have ${double} in balance")
    public void user_with_account_number_should_have_$_in_balance(Integer accountNum, double balance) {
        System.out.println("This is Then");
        System.out.println("Printing out the account number " + accountNum);
        System.out.println("Printing out balance amount " + balance);



    }
    @Then("user should see insufficient funds message")
    public void user_should_see_insufficient_funds_message() {
        System.out.println("This is error message checking");

    }

    @Given("user is on {string}")
    public void user_is_on(String envUrl) {
        System.out.println("Going to " + envUrl);
    }

}
