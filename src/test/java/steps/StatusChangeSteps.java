package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StatusChangeSteps {
    @Given("the task with the title {string} exists")
    public void the_task_with_the_title_exists(String title) {
        System.out.println("Title: " + title);

    }
    @Given("the task's current status is {string}")
    public void the_task_s_current_status_is(String status) {
        System.out.println("Status: " + status);

    }
    @Given("the task's start date is {string}")
    public void the_task_s_start_date_is(String startDate) {
        System.out.println("Start Date: " + startDate);

    }
    @Given("the task's due date year is {int}")
    public void the_task_s_due_date_year_is(Integer dueYear) {
        System.out.println("Due date year: " + dueYear);

    }
    @Given("the task's due date month is {int}")
    public void the_task_s_due_date_month_is(Integer dueDate) {
        System.out.println("Due date month: " +  dueDate);


    }
    @When("the user changes the task status to {string}")
    public void the_user_changes_the_task_status_to(String newStatus) {
        System.out.println("new Status: " + newStatus);

    }
    @Then("the task's status should be {string}")
    public void the_task_s_status_should_be(String string) {

    }
    @Then("the task's timeline should be updated with {string}")
    public void the_task_s_timeline_should_be_updated_with(String newTimeline) {
        System.out.println(newTimeline);

    }


}
