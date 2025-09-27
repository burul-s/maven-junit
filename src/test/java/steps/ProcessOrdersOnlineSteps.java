package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import models.Optimize;

import java.util.List;
import java.util.Map;

public class ProcessOrdersOnlineSteps {
    @Given("the user submits an online order with the following details:")
    public void the_user_submits_an_online_order_with_the_following_details(Map<String, String> lists) {
        System.out.println(lists.get("Order ID"));

    }
    @When("the order is processed and an invoice is generated")
    public void the_order_is_processed_and_an_invoice_is_generated() {

    }
    @Then("the invoice should match the submitted order details")
    public void the_invoice_should_match_the_submitted_order_details() {

    }

}
