package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import pages.root.BasePage;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[text()='My Account']")
	WebElement myAccountDropMenu;

	@FindBy(linkText = "Register")
	WebElement registerOption;

	@FindBy(linkText = "Login")
	WebElement loginOption;

	@FindBy(name = "search")
	WebElement searchBoxField;

	@FindBy(xpath = "//button[@class='btn btn-default btn-lg']")
	WebElement searchButton;

	public SearchPage clickOnSearchButton() {
		elementUtils.clickOnElement(searchButton);
		return new SearchPage(driver);
	}

	public void enterProductIntoSearchBox(String searchText) {
		elementUtils.enterTextIntoTheElement(searchBoxField, searchText);
	}

	public LoginPage selectLoginOption() {
		elementUtils.clickOnElement(loginOption);
		return new LoginPage(driver);
	}

	public void clickOnMyAccountDropMenu() {
		elementUtils.clickOnElement(myAccountDropMenu);
	}

	public RegisterPage selectRegisterOption() {
		elementUtils.clickOnElement(registerOption);
		return new RegisterPage(driver);
	}

}
