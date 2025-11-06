package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import pages.root.BasePage;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "input-email")
	WebElement emailField;

	@FindBy(id = "input-password")
	WebElement passwordField;

	@FindBy(xpath = "//input[@value='Login']")
	WebElement loginButton;

	@FindBy(xpath = "//div[@class='alert alert-danger alert-dismissible']")
	WebElement warningMessage;

	public String getWarningMessage() {
		return warningMessage.getText();
	}

	public MyAccountPage clickOnLoginButton() {
		elementUtils.clickOnElement(loginButton);
		return new MyAccountPage(driver);
	}

	public void enterEmail(String emailText) {
		elementUtils.enterTextIntoTheElement(emailField, emailText);
	}

	public void enterPassword(String passwordText) {
		elementUtils.enterTextIntoTheElement(passwordField, passwordText);
	}

}
