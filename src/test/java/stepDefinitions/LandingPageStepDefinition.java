package stepDefinitions;

import java.time.Duration;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import PageObjects.LandingPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjectManager.PageObjectManager;
import utils.TestContext;

public class LandingPageStepDefinition {
	public WebDriver driver;
	public String productName;
	public TestContext testContext;
	

	public LandingPageStepDefinition(TestContext testContext) {
		this.testContext = testContext;
	}

	@Given("User is on GreenKart HomePage")
	public void user_is_on_green_kart_home_page() {
				//System.out.println("blank");
	}

	@When("^User searched with shortname (.+) and extracted actual name of product$")
	public void user_searched_with_shortname_and_extracted_actual_name_of_product(String shortName)
			throws InterruptedException {		
		LandingPage loginPage= testContext.pageObjectManager.getLandingPage();
		loginPage.SearchProduct(shortName);
		loginPage.WaitforTextTobPresentinElementLocated(loginPage.getProductNameLocator(), shortName);
		testContext.productName = loginPage.getProductName()
				.split("-")[0].trim();
		System.out.println("Login productName= " + testContext.productName);
	}
   @When("^User adds (.+) of that product to Cart$")
   public void User_adds_of_that_product_to_Cart(String units) throws InterruptedException {
	   LandingPage loginPage= testContext.pageObjectManager.getLandingPage();
	  // Thread.sleep(5000);
	   loginPage.EnterProductQuantity(units);
	  // Thread.sleep(4000);
	   loginPage.AddToCart();
   }
}
