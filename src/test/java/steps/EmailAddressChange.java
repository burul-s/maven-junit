package steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

public class EmailAddressChange {
    @Given("the user is logged in")
    public void the_user_is_logged_in() {
        System.out.println("User is logged in");

    }
    @Given("the user is on the account setting page")
    public void the_user_is_on_the_account_setting_page() {
        System.out.println("User is on the account settings page");

    }
    @When("the user makes the following changes:")
    public void the_user_makes_the_following_changes(DataTable dataTable) {
        List<Map<String, String>> emailChanges = dataTable.asMaps(String.class, String.class);

        for (Map<String, String> row : emailChanges) {
            String existingEmail = row.get("Existing Email");
            String updatedEmail = row.get("Updated Email");

            System.out.println("Changing email from: " + existingEmail + " to: " + updatedEmail);
            // Simulate email change logic here (e.g., update in database, etc.)
        }

    }

}
