package utils;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pageObjectManager.PageObjectManager;

public class TestContext {
	public WebDriver driver;
	public String productName;
	public PageObjectManager pageObjectManager;
	public BaseClass base;
	public GenericUtils genericUtils;
	public String productUnits;
	public String AddedProduct;
	public TestContext() throws IOException {
		base= new BaseClass();
		driver= base.getDriver();
		genericUtils= new GenericUtils(driver);
		pageObjectManager= new PageObjectManager(driver);
	}
	
	
}
