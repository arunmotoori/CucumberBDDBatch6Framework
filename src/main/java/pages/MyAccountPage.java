package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import pages.root.BasePage;

public class MyAccountPage extends BasePage {

	public MyAccountPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//aside[@id='column-right']//a[text()='Logout']")
	WebElement rightColumnLogoutOption;

	@FindBy(xpath = "//span[text()='My Account']")
	WebElement myAccountDropMenu;

	@FindBy(linkText = "Logout")
	WebElement logoutOptionUnderMyAccountDropMenu;

	public void logoutUsingOptionUnderMyAccountDropMenu() {
		elementUtils.clickOnElement(logoutOptionUnderMyAccountDropMenu);
	}

	public void logoutUsingRightColumnOption() {
		elementUtils.clickOnElement(rightColumnLogoutOption);
	}

	public void selectMyAccountDropMenu() {
		elementUtils.clickOnElement(myAccountDropMenu);
	}

	public boolean isUserLoggedIn() {
		return elementUtils.isElementDisplayed(rightColumnLogoutOption);
	}

}
