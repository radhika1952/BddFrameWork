package pageObjectManager;

import org.openqa.selenium.WebDriver;

import PageObjects.CartPage;
import PageObjects.LandingPage;
import PageObjects.OfferPage;

public class PageObjectManager {
	WebDriver driver;
	 LandingPage loginPage;
	 OfferPage offerPage;
	 CartPage cartPage;
	public PageObjectManager(WebDriver driver) {
		this.driver=driver;
	}

	
	public LandingPage getLandingPage() {
		loginPage=new LandingPage(driver);
		return loginPage;
	}
	public OfferPage getOfferPage() {
		offerPage= new OfferPage(driver);
		return offerPage;
	}
	public CartPage getCartPage() {
		cartPage= new CartPage(driver);
		return cartPage;
	}
}
