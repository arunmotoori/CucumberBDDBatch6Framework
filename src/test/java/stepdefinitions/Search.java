package stepdefinitions;

import org.junit.Assert;

import factory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePage;
import stepdefinitions.base.Base;
import utils.CommonUtils;

public class Search extends Base {

	@Given("User is on the Home page")
	public void user_is_on_the_home_page() {

		prop = CommonUtils.loadPropertiesFile("\\src\\test\\resources\\Config\\ProjectConfig.properties");

		driver = DriverFactory.getDriver();

		homePage = new HomePage(driver);
	}

	@When("User enters existing product into the Search box field")
	public void user_enters_existing_product_into_the_search_box_field() {

		homePage.enterProductIntoSearchBox(prop.getProperty("existingProduct"));
	}

	@When("User clicks on Search button")
	public void user_clicks_on_search_button() {
		searchPage = homePage.clickOnSearchButton();
	}

	@Then("Product should be displayed in the search results")
	public void product_should_be_displayed_in_the_search_results() {

		Assert.assertTrue(searchPage.isProductDisplayedInSearchResults());

	}

	@When("User enters non existing product into the Search box field")
	public void user_enters_non_existing_product_into_the_search_box_field() {

		homePage.enterProductIntoSearchBox(prop.getProperty("nonExistingProduct"));
	}

	@Then("Proper message should be displayed in the search results")
	public void proper_message_should_be_displayed_in_the_search_results() {
		Assert.assertEquals("There is no product that matches the search criteria.",
				searchPage.getNoProductMachingMessage());
	}

	@When("User doesnt enter any product into the Search box field")
	public void user_doesnt_enter_any_product_into_the_search_box_field() {

		homePage.enterProductIntoSearchBox("");
	}

}
