package steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class WalletManagement {
    @Given("a user navigates to the wallet page")
    public void a_user_navigates_to_the_wallet_page() {

    }
    @When("the user makes the following purchases:")
    public void the_user_makes_the_following_purchases(DataTable dataTable) {
        //System.out.println(dataTable.cell(2,1));
       // System.out.println(dataTable.cell(2, 0));


       System.out.println(dataTable.row(3));// prints [Item B, $15.00]
       System.out.println(dataTable.cell(4, 0));      // "Item B"
       System.out.println(dataTable.cell(2, 1));      // "Item B"



    }
    @When("there is insufficient funds in the wallet to complete the purchases")
    public void there_is_insufficient_funds_in_the_wallet_to_complete_the_purchases() {

    }
    @Then("the user should see an {string} error message")
    public void the_user_should_see_an_error_message(String string) {

    }
    @When("the user tops up the wallet balance with the following amounts:")
    public void the_user_tops_up_the_wallet_balance_with_the_following_amounts(DataTable dataTable) {
        System.out.println(dataTable.row(3));
        System.out.println(dataTable.cell(4,0));

    }
    @When("the user tries to make the purchases again")
    public void the_user_tries_to_make_the_purchases_again() {

    }
    @Then("the user should see a confirmation message for the successful purchases")
    public void the_user_should_see_a_confirmation_message_for_the_successful_purchases() {
        System.out.println("Chemical reaction exercise");

    }



    //******************Chemical reactions exercise*************

    @Given("professor prepares to mix chemicals")
    public void professor_prepares_to_mix_chemicals() {

    }
    @When("the following chemical reactions are performed:")
    public void the_following_chemical_reactions_are_performed(DataTable dataTable) {
        System.out.println(dataTable.cell(2,2));
        System.out.println(dataTable.cell(4,1));
        System.out.println(dataTable.cell(3,1) + " + " + (dataTable.cell(2,0)));
       System.out.println(dataTable.row(1));
        System.out.println(dataTable.cell(2,3) + " + " + (dataTable.cell(3,3)));


    }
    @Then("result is obtained as the final product in each reaction")
    public void result_is_obtained_as_the_final_product_in_each_reaction() {

    }
    @Then("saved in the box to be carried out")
    public void saved_in_the_box_to_be_carried_out() {

    }
}


