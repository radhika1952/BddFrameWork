package stepDefinitions;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import utils.TestContext;

public class Hooks {
	public TestContext testContext;
	public Hooks(TestContext testContext) {
		this.testContext=testContext;
	}

	@After
	public void TearDown() throws IOException {
		testContext.base.getDriver().quit();
	}
	
	@AfterStep
	public void ScreenshotForFailedSteps(Scenario scenario) throws IOException {
		WebDriver driver= testContext.driver;
		if(scenario.isFailed()) {
		File source=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		byte[] byteFile=FileUtils.readFileToByteArray(source);
		scenario.attach(byteFile, "image/png", "image");}
		
			System.out.println("failed Step");
		}
	}
	

