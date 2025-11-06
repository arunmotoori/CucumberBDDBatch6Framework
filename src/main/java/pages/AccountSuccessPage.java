package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import pages.root.BasePage;

public class AccountSuccessPage extends BasePage {
	
	public AccountSuccessPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//aside[@id='column-right']//a[text()='Logout']")
	WebElement logoutOption;
	
	public boolean isUserLoggedIn() {
		return elementUtils.isElementDisplayed(logoutOption);
	}

}
