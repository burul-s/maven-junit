package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Project_Grading {
    @Given("the student name is {string}")
    public void the_student_name_is(String studentName) {
        System.out.println("Printing out student name: " + studentName);

    }
    @Given("the project mark for {string} is {int}")
    public void the_project_mark_for_is(String studentName, Integer grade) {
        System.out.println("Student name: " + studentName + " " + " and grade: " + grade);

    }
    @When("the system calculates the letter grade for {string} project mark")
    public void the_system_calculates_the_letter_grade_for_project_mark(String studentName) {
        System.out.println(studentName);

    }
    @Then("the system should display {string} grade as {string}")
    public void the_system_should_display_grade_as(String studentName, String character1) {
        System.out.println("Student name: " + studentName + " " + "CHaracter " + character1) ;

    }

}
