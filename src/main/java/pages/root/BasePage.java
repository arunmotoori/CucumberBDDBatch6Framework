package pages.root;

import org.openqa.selenium.WebDriver;

import utils.ElementUtils;

public class BasePage {
	
	public WebDriver driver;
	public ElementUtils elementUtils;
	
	public BasePage(WebDriver driver) {
		this.driver = driver;
		elementUtils = new ElementUtils(driver);
	}

}
