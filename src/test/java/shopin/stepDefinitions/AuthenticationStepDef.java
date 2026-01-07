package shopin.stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import shopin.Utilities.Utility;

public class AuthenticationStepDef {



    @Given("User clicks on myAccount")
    public void access_account_page(){

        Utility.hp.access_to_my_account();

    }

    @When("User enters a valid username {string} and a valid password {string} and clicks enter")

     public void connect(String username, String password){


        Utility.lp.connect(username,password);
    }

    @Then("User should be redirected to secure page with {string}")
    public void validate_redirection(String expected_username){


        Utility.lp.assert_text_is(expected_username);
    }



}
