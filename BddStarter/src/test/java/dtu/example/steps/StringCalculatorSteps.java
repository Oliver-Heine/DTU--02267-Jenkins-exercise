package dtu.example.steps;

import dtu.example.StringCalculator;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StringCalculatorSteps {
    private StringCalculator stringCalculator;
    private Exception exception;

    @Given("the String Calculator is initialized")
    public void the_string_calculator_is_initialized() {
        this.stringCalculator = new StringCalculator();
    }

    @When("I input the string {string}")
    public void i_input_the_string(String string) {
        final var input = string.replace("\\n", "\n");
        try {
            stringCalculator.add(input);
        } catch (IllegalArgumentException e) {
            exception = e;
        }
    }

    @Then("the result should be {int}")
    public void theResultShouldBe(int expectedResult) {
        assertEquals(expectedResult, stringCalculator.getFinalNumber());
    }

    @Then("an exception should be thrown with message {string}")
    public void an_exception_should_be_thrown_with_message(String string) {
        assertEquals(IllegalArgumentException.class, exception.getClass());
        assertEquals(string, exception.getMessage());
    }

}
