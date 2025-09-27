package steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

import java.util.Map;

public class ComputerModelConfiguration {
    @Given("the need to configure a new computer model")
    public void the_need_to_configure_a_new_computer_model() {
        System.out.println("Configuring a new computer model");

    }
    @Given("the following details are provided:")
    public void the_following_details_are_provided(DataTable dataTable) {
        System.out.println("Following details provided");
        Map<String , String > compMap = dataTable.asMap(String.class, String.class);
        for(Map.Entry<String, String > entry : compMap.entrySet()){
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

    }
    @Then("a new computer model should be successfully configured with the provided details")
    public void a_new_computer_model_should_be_successfully_configured_with_the_provided_details() {
        System.out.println("A new computer successfully configured");


    }

}
