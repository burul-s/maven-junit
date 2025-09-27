package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import models.Claim;

import java.util.List;

public class ScenarioOutlineSteps {
    @Given("some precondition")
    public void some_precondition() {
        System.out.println("Some precondition step");

    }
    @When("some action is performed with {string}")
    public void some_action_is_performed_with(String string) {
        System.out.println("When step: " + string);

    }
    @Then("some expected outcome is achieved with {string}")
    public void some_expected_outcome_is_achieved_with(String string) {

        System.out.println("Then step: " + string);
        System.out.println("Breakkkkkkkkkkkkkkkkkkkkkk");
    }





    @Given("the customer has {string} coverage")
    public void the_customer_has_coverage(String string) {
        System.out.println("Given Step: " + string);

    }
    @Given("the customer has a claim with the following details:")
    public void the_customer_has_a_claim_with_the_following_details(List<Claim> claim) {
        for(Claim claims : claim){
            System.out.println(claims.getClaimID());
            System.out.println(claims.getAmount());
            System.out.println(claims.getDescription());
            System.out.println(claims.getDate());
            System.out.println(claims.getSupportingDocuments());

        }

    }
    @When("the customer submits the claim")
    public void the_customer_submits_the_claim() {
        System.out.println("Submit");

    }
    @Then("the claim should be processed successfully")
    public void the_claim_should_be_processed_successfully() {
        System.out.println("validate");

    }


}
