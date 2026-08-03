package Runner;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Login2steps {
    @Given("User should be logged in and present on his wall")
    public void userShouldBeLoggedInAndPresentOnHisWall() {
        System.out.println("User should be logged in and present on his wall");
    }

    @When("I type the message in text box")
    public void iTypeTheMessageInTextBox() {
        System.out.println("I type the message in text box");
    }

    @And("Click on post button")
    public void clickOnPostButton() {
        System.out.println("Click on post button");
    }

    @Then("the message should get posted")
    public void theMessageShouldGetPosted() {
        System.out.println("the message should get posted");
    }


}
