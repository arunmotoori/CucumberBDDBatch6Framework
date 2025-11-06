package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import pages.root.BasePage;

public class SearchPage extends BasePage {

	public SearchPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(linkText = "HP LP3065")
	WebElement hpProduct;

	@FindBy(xpath = "//h2/following-sibling::p")
	WebElement noProductMatchingMessage;

	public String getNoProductMachingMessage() {
		return elementUtils.getTextFromElement(noProductMatchingMessage);
	}

	public boolean isProductDisplayedInSearchResults() {
		return elementUtils.isElementDisplayed(hpProduct);
	}
}
