package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import pages.root.BasePage;

public class RegisterPage extends BasePage {

	public RegisterPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "input-firstname")
	WebElement firstNameField;

	@FindBy(id = "input-lastname")
	WebElement lastNameField;

	@FindBy(id = "input-email")
	WebElement emailAddressField;

	@FindBy(id = "input-telephone")
	WebElement telephoneField;

	@FindBy(id = "input-password")
	WebElement passwordField;

	@FindBy(id = "input-confirm")
	WebElement passwordConfirmField;

	@FindBy(name = "agree")
	WebElement privacyPolicyField;

	@FindBy(xpath = "//input[@value='Continue']")
	WebElement continueButton;

	@FindBy(xpath = "//input[@name='newsletter'][@value='1']")
	WebElement yesNewsletterOption;

	public void selectYesNewsletterOption() {
		elementUtils.clickOnElement(yesNewsletterOption);
	}

	public AccountSuccessPage clickOnContinueButton() {
		elementUtils.clickOnElement(continueButton);
		return new AccountSuccessPage(driver);
	}

	public void selectPrivacyPolicy() {
		elementUtils.clickOnElement(privacyPolicyField);
	}

	public void enterFirstName(String firstNameText) {
		elementUtils.enterTextIntoTheElement(firstNameField, firstNameText);
	}

	public void enterLastName(String lastNameText) {
		elementUtils.enterTextIntoTheElement(lastNameField, lastNameText);
	}

	public void enterEmailAddress(String emailAddressText) {
		elementUtils.enterTextIntoTheElement(emailAddressField, emailAddressText);
	}

	public void enterTelephoneNumber(String telephoneNumberText) {
		elementUtils.enterTextIntoTheElement(telephoneField, telephoneNumberText);
	}

	public void enterPassword(String passwordText) {
		elementUtils.enterTextIntoTheElement(passwordField, passwordText);
	}

	public void enterCofirmPassword(String passwordText) {
		elementUtils.enterTextIntoTheElement(passwordConfirmField, passwordText);
	}

}
