package Runner;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class MyStepdefs {
    @Given("user is on landing page")
    public void userIsOnLandingPage() {
        System.out.println("Login feature called");
        System.out.println("Git testing");
    }

    @When("user enters username and password")
    public void userEntersUsernameAndPassword() {
        System.out.println("user enters u and pass");
    }

    @And("click on login button")
    public void clickOnLoginButton() {
        System.out.println("clock on login button");
    }

    @Then("user is navigated to login page")
    public void userIsNavigatedToLoginPage() {
        System.out.println("user is navigated");
    }


}
