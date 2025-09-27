package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class NumericCalculation {
    private double initialValue;
    private double anotherNumber;
    private double result;
    @Given("the initial value is {double}")
    public void the_initial_value_is(Double value) {
        this.initialValue = value;
        System.out.println("The initial value: " + value);
    }
    @Given("another number is {double}")
    public void another_number_is(Double value) {
        this.anotherNumber = value;
        System.out.println("Another number: " + value);
    }
    @When("the system adds the two numbers")
    public void the_system_adds_the_two_numbers() {
        System.out.println("Addition of two numbers: ");
    }
    @Then("the result should be {double}")
    public void the_result_should_be(Double double1) {
        result = initialValue+anotherNumber;
        System.out.println("Expected: " + double1);
        System.out.println("The result: (Calculated)" + result);
    }

    @When("the system subtracts the second number from the initial value")
    public void the_system_subtracts_the_second_number_from_the_initial_value() {
        result = initialValue - anotherNumber;
        System.out.println("Subtraction of two numbers: ");

    }
    @Then("the result should be {int}")
    public void the_result_should_be(Integer int1) {
        result = initialValue-anotherNumber;
        System.out.println("Result: " + (int)result);

    }
    @When("the system multiplies the two numbers")
    public void the_system_multiplies_the_two_numbers() {
        result = initialValue * anotherNumber;
        System.out.println("Multiplication of two numbers: " + result);


    }
    @When("the system divides the initial value by the second number")
    public void the_system_divides_the_initial_value_by_the_second_number() {
        result = initialValue/anotherNumber;
        System.out.println("Division result: " + result);

    }
    @When("the system calculates the square root of the initial value")
    public void the_system_calculates_the_square_root_of_the_initial_value() {
        result = Math.sqrt(initialValue);
        System.out.println("Square root: " + result);

    }
    @When("the system calculates the square of the initial value")
    public void the_system_calculates_the_square_of_the_initial_value() {
        System.out.println("Square root");

    }
    @When("the system calculates the cube of the initial value")
    public void the_system_calculates_the_cube_of_the_initial_value() {
        result = initialValue*initialValue*initialValue;
        System.out.println("Cube: " + result);

    }
    @When("rounds it to the nearest integer")
    public void rounds_it_to_the_nearest_integer() {
        result = Math.round(result);
        System.out.println("Rounded result: " + result );

    }
    @When("the system calculates the initial value raised to the power of the second number")
    public void the_system_calculates_the_initial_value_raised_to_the_power_of_the_second_number() {
        result = Math.pow(initialValue, anotherNumber);
        System.out.println("Power (with second number): "  + result);

    }
    @When("the system calculates the initial value raised to the power of {int}")
    public void the_system_calculates_the_initial_value_raised_to_the_power_of(Integer int1) {
        result = Math.pow(initialValue, int1);
        System.out.println("Power (with int1): " + result);


    }

}
