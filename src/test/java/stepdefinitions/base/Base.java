package stepdefinitions.base;

import java.util.Properties;

import org.openqa.selenium.WebDriver;

import pages.AccountSuccessPage;
import pages.HomePage;
import pages.LoginPage;
import pages.MyAccountPage;
import pages.RegisterPage;
import pages.SearchPage;

public class Base {
	
	public WebDriver driver;
	public Properties prop;
	public HomePage homePage;
	public LoginPage loginPage;
	public MyAccountPage myAccountPage;
	public RegisterPage registerPage;
	public AccountSuccessPage accountSuccessPage;
	public SearchPage searchPage;

}
