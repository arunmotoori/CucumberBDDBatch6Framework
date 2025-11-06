package hooks;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import factory.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.CommonUtils;

public class MyHooks {
	
	WebDriver driver;
	
	@Before
	public void setup() {
		Properties prop = CommonUtils.loadPropertiesFile("\\src\\test\\resources\\Config\\ProjectConfig.properties");
		driver = DriverFactory.openBrowserAndApplicationURL(prop);
	}
	
	@After
	public void tearDown(Scenario scenario) {
		WebDriver driver = DriverFactory.getDriver();
		if (scenario.isFailed()) {
			File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		    String screenshotPath = System.getProperty("user.dir")+"\\Screenshots\\" + scenario.getName() + ".png";
		    try {
				Files.copy(screenshot.toPath(), new File(screenshotPath).toPath());
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
        }
		driver.quit();
	}

}
