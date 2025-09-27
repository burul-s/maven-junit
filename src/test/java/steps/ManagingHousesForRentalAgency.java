package steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ManagingHousesForRentalAgency {
    @Given("a list of houses held by a rental agency with the following details:")
    public void a_list_of_houses_held_by_a_rental_agency_with_the_following_details(DataTable dataTable) {
        System.out.println(dataTable.cell(3,3));
        System.out.println(dataTable.row(4));


    }
    @When("the agency needs to manage the houses' details")
    public void the_agency_needs_to_manage_the_houses_details() {

    }
    @Then("the agency should be able to access and modify information about each house, including price per night, number of rooms, maximum guests, Wi-Fi availability, parking availability, address, and check-in\\/check-out times.")
    public void the_agency_should_be_able_to_access_and_modify_information_about_each_house_including_price_per_night_number_of_rooms_maximum_guests_wi_fi_availability_parking_availability_address_and_check_in_check_out_times() {

    }


}
