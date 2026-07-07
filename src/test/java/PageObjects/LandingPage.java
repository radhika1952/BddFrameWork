package PageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class LandingPage {
	public WebDriver driver;
	public LandingPage(WebDriver driver) {
		this.driver=driver;
	}
	
	By SearchBox= By.cssSelector("input[type='search']");
	By ProductName = By.cssSelector("h4.product-name");
	By ProductQuantity = By.cssSelector("input.quantity");
	By AddToCart = By.xpath("//button[text()='ADD TO CART']");
	By ProductAddedMsg = By.cssSelector("button.added");
public void SearchProduct(String name) {
	driver.findElement(SearchBox).sendKeys(name);
}
public String getProductName() {
	return driver.findElement(ProductName).getText();
}
public By getProductNameLocator() {
	return ProductName;
}
public void WaitforTextTobPresentinElementLocated(By locator, String name) {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, name));
}
public void EnterProductQuantity(String quantity) {
	driver.findElement(ProductQuantity).clear();
	driver.findElement(ProductQuantity).sendKeys(quantity);
}
public boolean isProductAdded() {
	return driver.findElement(ProductAddedMsg).isDisplayed();
}
public void AddToCart() {
	driver.findElement(AddToCart).click();
	Assert.assertTrue(isProductAdded());
	
}
}
