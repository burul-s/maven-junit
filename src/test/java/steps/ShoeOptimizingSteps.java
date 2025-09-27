package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import models.ShoeOrder;

import java.util.Map;

public class ShoeOptimizingSteps {
    private ShoeOrder submittedOrder;
    private ShoeOrder generatedInvoice;
    @Given("the user submits a shoe order with the following details:")
    public void the_user_submits_a_shoe_order_with_the_following_details(Map<String, String> entry) {

        System.out.println("Submitted order: "  + entry.get("Order ID"));
        System.out.println("Customer Name: "  + entry.get("Customer Name"));
        System.out.println("Shipping Address: "  + entry.get("Shipping Address"));
        System.out.println("Billing Address: "  + entry.get("Billing Address"));
        System.out.println("Shoe model: "  + entry.get("Shoe Model"));

    }
    @When("the user processes the shoe order and generates the invoice")
    public void the_user_processes_the_shoe_order_and_generates_the_invoice() {

    }
    @Then("the invoice should match the submitted shoe order details")
    public void the_invoice_should_match_the_submitted_shoe_order_details() {

    }


}
