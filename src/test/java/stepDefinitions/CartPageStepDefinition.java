package stepDefinitions;

import org.testng.Assert;

import PageObjects.CartPage;
import io.cucumber.java.en.Then;
import utils.TestContext;

public class CartPageStepDefinition {
	public TestContext testContext;
	public CartPage cartPage;
	
	public CartPageStepDefinition(TestContext testContext) {
		this.testContext=testContext;		
	}
	
	@Then("^Cart is having added (.+) of (.+)$")
	public void Cart_is_having_added(String units, String vegetable) throws InterruptedException {
		cartPage=testContext.pageObjectManager.getCartPage();
		cartPage.GoToCart();
		cartPage.waitForProceedCheckOut();
		cartPage.ProceedToCheckOut();
		Thread.sleep(5000);
		cartPage.Verify_VegName_quantity_InCheckOut(units, testContext.productName);
		
	}
	
	@Then("Apply,PlaceOrder buttons are Available as enabled")
	public void apply_place_order_buttons_are_available_as_enabled() {
		Assert.assertTrue(cartPage.isApplyButtonEnabled());
		Assert.assertTrue(cartPage.isPlaceOrderButtonEnabled());
	}

}
