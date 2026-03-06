package stepdefinitions;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import utils.DriverFactory;

public class LoginSteps {
	private LoginPage loginPage;
    private final WebDriver baseDriver;

    public LoginSteps() {
        //loginPage = new LoginPage(DriverFactory.getDriver());
        baseDriver = DriverFactory.getBaseDriver();
    }

    @Given("User navigates to login page")
    public void userNavigatesToLoginPage() {
        baseDriver.get("https://the-internet.herokuapp.com/login");
        loginPage = new LoginPage(DriverFactory.getDriver());
    }

    @When("User enters username {string}")
    public void userEntersUsername(String username) {
        loginPage.enterUsername(username);
    }

    @When("User enters password {string}")
    public void userEntersPassword(String password) {
        loginPage.enterPassword(password);
    }

    @When("User clicks login")
    public void userClicksLogin() {
        loginPage.clickLogin();
    }

    @Then("User should be logged in")
    public void userShouldBeLoggedIn() {
        // Add assertion here
        System.out.println("Login step executed");
    }
}
