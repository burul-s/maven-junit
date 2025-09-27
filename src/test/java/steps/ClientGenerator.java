package steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

import java.util.Map;

public class ClientGenerator {
    @Given("the need to generate new client")
    public void the_need_to_generate_new_client() {
        System.out.println("Generating a new client");

    }
    @Given("the following parameters are provided:")
    public void the_following_parameters_are_provided(DataTable dataTable) {
       Map<String, String> clientMap = dataTable.asMap(String.class, String.class);
       for(Map.Entry<String, String> entry : clientMap.entrySet()){
           System.out.println(entry.getKey() + ": " + entry.getValue());
       }
    }
    @Then("a new client should be successfully generated with the provided details")
    public void a_new_client_should_be_successfully_generated_with_the_provided_details() {
        System.out.println("A new client successfully generated");
    }


}
