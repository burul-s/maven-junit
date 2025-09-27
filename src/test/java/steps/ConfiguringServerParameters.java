package steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.Map;

public class ConfiguringServerParameters {
    @Given("the server needs to be configured")
    public void the_server_needs_to_be_configured() {
        System.out.println("The server needs to be configured");

    }
    @When("the host is set to {string}")
    public void the_host_is_set_to(String string) {
        System.out.println("The host set to: -> " + string);

    }
    @When("the following changes should be applied:")
    public void the_following_changes_should_be_applied(DataTable dataTable) {
        System.out.println("Following changes: ");
        Map<String, String> configParams = dataTable.asMap(String.class, String.class);
        for (Map.Entry<String, String> entry : configParams.entrySet()) {
            System.out.println("Configuring " + entry.getKey() + " to: " + entry.getValue());
        }


    }
    @Then("the server should be successfully configured with the provided parameters")
    public void the_server_should_be_successfully_configured_with_the_provided_parameters() {
        System.out.println("Server configured successfully with all parameters.");

    }

}
