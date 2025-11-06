package stepdefinitions;

import java.util.Map;

import org.junit.Assert;

import factory.DriverFactory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePage;
import stepdefinitions.base.Base;
import utils.CommonUtils;

public class Register extends Base {

	@Given("User navigates to Register Account page")
	public void user_navigates_to_register_account_page() {

		prop = CommonUtils.loadPropertiesFile("\\src\\test\\resources\\Config\\ProjectConfig.properties");

		driver = DriverFactory.getDriver();

		homePage = new HomePage(driver);
		homePage.clickOnMyAccountDropMenu();
		registerPage = homePage.selectRegisterOption();

	}

	@When("User enters below fields")
	public void user_enters_below_fields(DataTable dataTable) {

		Map<String, String> map = dataTable.asMap();
		registerPage.enterFirstName(map.get("firstName"));
		registerPage.enterLastName(map.get("lastName"));
		registerPage.enterEmailAddress(CommonUtils.generateEmailWithNanoTime());
		registerPage.enterTelephoneNumber(map.get("telephone"));
		registerPage.enterPassword(map.get("password"));
		registerPage.enterCofirmPassword(map.get("password"));

	}

	@When("User selects Privacy Policy field")
	public void user_selects_privacy_policy_field() {
		registerPage.selectPrivacyPolicy();
	}

	@When("User clicks on Continue button")
	public void user_clicks_on_continue_button() {
		accountSuccessPage = registerPage.clickOnContinueButton();
	}

	@When("User selects Yes option for Newsletter")
	public void user_selects_yes_option_for_newsletter() {
		registerPage.selectYesNewsletterOption();
	}

	@Then("User should get logged in")
	public void user_should_get_logged_in() {
		Assert.assertTrue(accountSuccessPage.isUserLoggedIn());
	}

	@Then("User should be navigated to Account Success page")
	public void user_should_be_navigated_to_account_success_page() {
		Assert.assertEquals("Your Account Has Been Created!", driver.getTitle());
	}

}
