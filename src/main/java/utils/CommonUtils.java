package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class CommonUtils {

	public static String generateEmailWithNanoTime() {
		long nanoTime = System.nanoTime();
		return "user_" + nanoTime + "@example.com";
	}
	
	public static Properties loadPropertiesFile(String filePath) {
		
		Properties prop = new Properties();

		try {
			FileInputStream fis = new FileInputStream(
					System.getProperty("user.dir") + "\\src\\test\\resources\\Config\\ProjectConfig.properties");
			prop.load(fis);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		return prop;
		
	}
	
}
