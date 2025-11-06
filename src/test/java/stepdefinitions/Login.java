package stepdefinitions;

import org.junit.Assert;

import factory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePage;
import stepdefinitions.base.Base;
import utils.CommonUtils;

public class Login extends Base {

	@Given("User navigates to Login page")
	public void user_navigates_to_login_page() {

		prop = CommonUtils.loadPropertiesFile("\\src\\test\\resources\\Config\\ProjectConfig.properties");
		driver = DriverFactory.getDriver();

		homePage = new HomePage(driver);
		homePage.clickOnMyAccountDropMenu();
		loginPage = homePage.selectLoginOption();

	}

	@When("User enters valid email and valid password into the fields")
	public void user_enters_valid_email_and_valid_password_into_the_fields() {

		loginPage.enterEmail(prop.getProperty("validEmail"));
		loginPage.enterPassword(prop.getProperty("validPassword"));

	}

	@When("User clicks on Login button")
	public void user_clicks_on_login_button() {

		myAccountPage = loginPage.clickOnLoginButton();

	}

	@Then("User should get logged in successfully")
	public void user_should_get_logged_in_successfully() {
		Assert.assertTrue(myAccountPage.isUserLoggedIn());
	}

	@Then("User should be taken to My Account page")
	public void user_should_be_taken_to_my_account_page() {
		Assert.assertEquals("My Account", driver.getTitle());
	}

	@When("User enters invalid email and invalid password into the fields")
	public void user_enters_invalid_email_and_invalid_password_into_the_fields() {

		loginPage.enterEmail(CommonUtils.generateEmailWithNanoTime());
		loginPage.enterPassword(prop.getProperty("invalidPassword"));

	}

	@Then("User should not get loggedin")
	public void user_should_not_get_loggedin() {
		Assert.assertEquals("Account Login", driver.getTitle());
	}

	@Then("User should get a proper warning message")
	public void user_should_get_a_proper_warning_message() {
		Assert.assertTrue(
				loginPage.getWarningMessage().contains("Warning: No match for E-Mail Address and/or Password."));
	}

	@When("User enters invalid email and valid password into the fields")
	public void user_enters_invalid_email_and_valid_password_into_the_fields() {

		loginPage.enterEmail(CommonUtils.generateEmailWithNanoTime());
		loginPage.enterPassword(prop.getProperty("validPassword"));

	}

	@When("User enters valid email and invalid password into the fields")
	public void user_enters_valid_email_and_invalid_password_into_the_fields() {

		loginPage.enterEmail(prop.getProperty("validEmailTwo"));
		loginPage.enterPassword(prop.getProperty("invalidPassword"));

	}

	@When("User dont enter any credentials into the email and password fields")
	public void user_dont_enter_any_credentials_into_the_email_and_password_fields() {

		loginPage.enterEmail("");
		loginPage.enterPassword("");

	}

}
