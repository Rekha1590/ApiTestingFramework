package Stepdefinitions;
import io.cucumber.java.en.Given;

import io.cucumber.java.en.Then;

import io.cucumber.java.en.When;

public class userSteps {
    @Given("User is on login page")

    public void user_is_on_login_page() {

        System.out.println("Login Page");

    }

    @When("User enters valid credentials")

    public void user_enters_valid_credentials() {

        System.out.println("Entering credentials");

    }

    @Then("User should login successfully")

    public void user_should_login_successfully() {

        System.out.println("Login Successful");

    }


}
