package stepdefinitions;

import org.junit.Assert;

import factory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePage;
import stepdefinitions.base.Base;
import utils.CommonUtils;

public class Logout extends Base {

	@Given("User is logged in")
	public void user_is_logged_in() {

		prop = CommonUtils.loadPropertiesFile("\\src\\test\\resources\\Config\\ProjectConfig.properties");

		driver = DriverFactory.getDriver();

		homePage = new HomePage(driver);
		homePage.clickOnMyAccountDropMenu();
		loginPage = homePage.selectLoginOption();

		loginPage.enterEmail(prop.getProperty("validEmail"));
		loginPage.enterPassword(prop.getProperty("validPassword"));
		myAccountPage = loginPage.clickOnLoginButton();

	}

	@When("User clicks on My Account drop menu")
	public void user_clicks_on_my_account_drop_menu() {

		myAccountPage.selectMyAccountDropMenu();

	}

	@When("User clicks on Logout option")
	public void user_clicks_on_logout_option() {
		myAccountPage.logoutUsingOptionUnderMyAccountDropMenu();
	}

	@Then("User should get logged out")
	public void user_should_get_logged_out() {
		Assert.assertEquals("Account Logout", driver.getTitle());
	}

	@When("User clicks on Logout option from Right Column options")
	public void user_clicks_on_logout_option_from_right_column_options() {
		myAccountPage.logoutUsingRightColumnOption();
	}

}
