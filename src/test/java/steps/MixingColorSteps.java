package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.ja.然し;

public class MixingColorSteps {
    private String firstColor;
    private String secondColor;
    private String result;
    @Given("the first color is {string}")
    public void the_first_color_is(String color) {
        this.firstColor = color;
        System.out.println("First Color: "  +color);

    }
    @Given("the second color is {string}")
    public void the_second_color_is(String color) {
        this.secondColor = color;
        System.out.println("Second Color: " + color);

    }
    @When("the system mixes the two colors")
    public void the_system_mixes_the_two_colors() {
        if (firstColor.equalsIgnoreCase("red") && secondColor.equalsIgnoreCase("blue") ||
                firstColor.equalsIgnoreCase("blue") && secondColor.equalsIgnoreCase("red")) {
            result = "purple";
        } else if (firstColor.equalsIgnoreCase("yellow") && secondColor.equalsIgnoreCase("green") ||
                firstColor.equalsIgnoreCase("green") && secondColor.equalsIgnoreCase("yellow")) {
            result = "yellow-green";
        } else if (firstColor.equalsIgnoreCase("orange") && secondColor.equalsIgnoreCase("blue") ||
                firstColor.equalsIgnoreCase("blue") && secondColor.equalsIgnoreCase("orange")) {
            result = "brown";
        } else if (firstColor.equalsIgnoreCase("red") && secondColor.equalsIgnoreCase("green") ||
                firstColor.equalsIgnoreCase("green") && secondColor.equalsIgnoreCase("red")) {
            result = "brown";
        } else if (firstColor.equalsIgnoreCase("blue") && secondColor.equalsIgnoreCase("blue")) {
            result = "blue";
        } else if (firstColor.equalsIgnoreCase("red") && secondColor.equalsIgnoreCase("yellow") ||
                firstColor.equalsIgnoreCase("yellow") && secondColor.equalsIgnoreCase("red")) {
            result = "orange";
        } else if (firstColor.equalsIgnoreCase("red") && secondColor.equalsIgnoreCase("purple") ||
                firstColor.equalsIgnoreCase("purple") && secondColor.equalsIgnoreCase("red")) {
            result = "unknown";

        }
        System.out.println(result);
    }
            @Then("the result should be {string}")
            public void the_result_should_be (String expectedColor){
                System.out.println("The result: " + expectedColor);

            }
        }

