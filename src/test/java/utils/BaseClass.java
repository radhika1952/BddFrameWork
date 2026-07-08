package utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BaseClass {
	WebDriver driver;
	Properties prop = new Properties();

	public WebDriver getDriver() throws IOException {
		FileInputStream fil = new FileInputStream(
				System.getProperty("user.dir") + "\\src\\test\\resources\\GlobalProperties.properites");
		prop.load(fil);
		String url = prop.getProperty("DEV_URL");
		String browser_properties = prop.getProperty("browser");
		String browser_maven= System.getProperty("browser");
		String browser= browser_maven!=null?browser_maven:browser_properties;
		if (driver == null && browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
			System.out.println("just for git change");
		} else if (driver == null && browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
			//System.out.println("just for git change");
		} else if (driver == null && browser.equalsIgnoreCase("Edge"))
			driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get(url);
		return driver;
	}

}
