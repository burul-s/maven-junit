package steps;


import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.datatable.DataTable;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import models.HotelManagementRating;
import models.Order;




public class DataTablesDemoSteps {
//    @Given("a bank account with account number {string} and balance {string} is USD")
//    public void a_bank_account_with_account_number_and_balance_is_usd(String string, String string2) {
//
//    }
//    @Given("a bank account with account number {string} and balance {string} in EUR")
//    public void a_bank_account_with_account_number_and_balance_in_eur(String string, String string2) {
//
//    }
//    @When("i transfer ${int} from account {string} to account {string} in EUR")
//    public void i_transfer_$_from_account_to_account_in_eur(Integer int1, String string, String string2) {
//
//    }
//    @Then("the account balance for account {string} should be {string}")
//    public void the_account_balance_for_account_should_be(String string, String string2) {
//
//    }

    ////////////////Data Table Below///////////////
    @Given("the following bank accounts with their respective balances:")
    public void the_following_bank_accounts_with_their_respective_balances(DataTable dataTable) {
        System.out.println(dataTable.cell(1,1));
        System.out.println(dataTable.cell(3,0));
    }
    @When("I transfer the following amounts between accounts:")
    public void i_transfer_the_following_amounts_between_accounts(DataTable dataTable) {
        System.out.println(dataTable.cell(2,2));

    }
    @Then("the account balances should be updated as follows:")
    public void the_account_balances_should_be_updated_as_follows(DataTable dataTable) {
        System.out.println(dataTable.cell(1,2));

    }


      //*************Data Table to list of Maps (List<Map>)***************

    @Given("the following orders exists")
    public void the_following_orders_exists(List<Map<String, String>> orders) {
        System.out.println(orders.get(0).get("Product"));
        String product2 = orders.get(2).get("Product");
        System.out.println(product2);
        String quantity3 = orders.get(1).get("Quantity");

        System.out.println(quantity3);

        for (Map<String , String> mapVar : orders){
            System.out.println(mapVar.get("Order ID"));
            System.out.println(mapVar.get("Product"));
            System.out.println(mapVar.get("Quantity"));

        }
    }


    // ***********Compare Cars exercise*****************

    @Given("a list of cars with their characteristics:")
    public void a_list_of_cars_with_their_characteristics(List<Map<String, String>> cars) {
        System.out.println(cars.get(0).get("Car"));
        System.out.println(cars.get(3).get("Car"));
        System.out.println(cars.get(2).get("Type"));

        for(Map<String, String> car : cars){
            System.out.println(car.get("Fuel Type"));
        }
    }





    //another exercise (Order class in model package), dataTransformer
    @Given("the following orders exist in the db:")
    public void the_following_orders_exist_in_the_db(List<Order> orders) {
        for(Order order : orders){
            System.out.println(order.getOrderId());
            System.out.println(order.getQuantity());
            System.out.println(order.getProduct());
        }
    }


    @Given("a list of hotels with the following details:")
    public void a_list_of_hotels_with_the_following_details(List<HotelManagementRating> hotel) {

        for(HotelManagementRating hotelManagementRating : hotel){
            System.out.println(hotelManagementRating.getLocation());

        }
    }
    @When("the hotel management team needs to access and modify hotel details")
    public void the_hotel_management_team_needs_to_access_and_modify_hotel_details() {

    }
    @Then("the team should be able to manage information about each hotel, including its name, location, star rating, available room types, and average guest rating.")
    public void the_team_should_be_able_to_manage_information_about_each_hotel_including_its_name_location_star_rating_available_room_types_and_average_guest_rating() {

    }


}
