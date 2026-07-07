package stepDefinitions;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import PageObjects.OfferPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.TestContext;

public class OfferPageStepDefinition {
	public WebDriver driver;
	public TestContext testContext;
	public String prodName;
	public OfferPage offerPage;
	public OfferPageStepDefinition(TestContext testContext) {
		this.testContext=testContext;
	}
	public void switchToTopDeals() {
		 offerPage.clickTopDeals();
		 testContext.genericUtils.SwitchToTab();
		/*if(!testContext.driver.getCurrentUrl().equalsIgnoreCase("https://rahulshettyacademy.com/seleniumPractise/#/offers")) {
			testContext.genericUtils.SwitchToTab();
		}*/
	}
	@Then("^User searched with same shortname (.+) in offers page to check if proudct exists$")
	public void user_searched_with_same_shortname_in_offers_page_to_check_if_proudct_exists(String shortName) throws InterruptedException {
		//offerPage = new OfferPage(testContext.driver);
		offerPage= testContext.pageObjectManager.getOfferPage();
		switchToTopDeals();
	   offerPage.SearchInOffers(shortName);
	   Thread.sleep(5000);
	   prodName=offerPage.GetProductNameInOffers();
	   System.out.println("prodName= "+prodName);
	   Assert.assertEquals(testContext.productName, prodName);
	   
	}


}
