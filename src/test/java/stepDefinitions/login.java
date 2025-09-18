package stepDefinitions;

import driver.DriverManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.LoginPage;

public class login {

    private LoginPage loginPage = new LoginPage();

    @Given("user launches the SauceDemo application")
    public void userLaunchesTheSauceDemoApplication() {
        DriverManager.getDriver().get("https://www.saucedemo.com/v1/");

    }

    @When("user login with username {string} and password {string}")
    public void userLoginWithUsernameAndPassword(String uname, String pwd) {

        loginPage.enterUserName(uname);
        loginPage.enterPassword(pwd);
        loginPage.clickLogin();
    }

    @Then("user should see the products page")
    public void userShouldSeeTheProductsPage() {

        Assert.assertTrue(loginPage.isProductPageDisplayed());
    }
}
