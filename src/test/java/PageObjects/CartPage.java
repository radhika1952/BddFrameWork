package PageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class CartPage {
WebDriver driver;
String vegetableName;
String Quantity;
public CartPage(WebDriver driver) {
	this.driver=driver;
	
}
By cartLink = By.cssSelector("a.cart-icon");
By checkOut = By.xpath("//button[text()='PROCEED TO CHECKOUT']");
By checkOutTable = By.cssSelector("table#productCartTables tbody tr");
By ApplyButton = By.cssSelector("button.promoBtn");
By PlaceOrder = By.xpath("//button[text()='Place Order']");

public void GoToCart() {
	driver.findElement(cartLink).click();
}
public void ProceedToCheckOut() {
	driver.findElement(checkOut).click();
}
public void Verify_VegName_quantity_InCheckOut(String quantity, String vegName) {
	List<WebElement> veggies = driver.findElements(checkOutTable);
	int total_rows= driver.findElements(checkOutTable).size();
	System.out.println("total_rows= "+total_rows);
	for(WebElement veg:veggies) {
		 System.out.println("veg row details= "+ veg.getText());
		String vegetable= veg.findElement(By.xpath(".//td[2]//p[1]")).getText();
		System.out.println("vegetable= "+vegetable);
		vegetableName= vegetable.split("-")[0].trim();
		System.out.println("passed Vegname= "+vegName);
		System.out.println("trimmed finout veg name= "+vegetableName);
		if(vegetableName.equalsIgnoreCase(vegName)) {
			Quantity= veg.findElement(By.xpath(".//td[3]//p[1]")).getText();
			System.out.println("quantity= "+quantity);
			break;
		}
	}
	String randomcheck= driver.findElement(By.xpath("//table[@class='cartTable']//tbody//tr//td[2]")).getText();
	System.out.println("randomcheck= "+randomcheck);
	Assert.assertEquals(Quantity, quantity,"Quantity is NOT marching");
	Assert.assertEquals(vegetableName, vegName);
	
	
}
public void waitForProceedCheckOut() {
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
	wait.until(ExpectedConditions.visibilityOfElementLocated(checkOut));
}
public WebElement getApplyButton() {
	return driver.findElement(ApplyButton);
}
public boolean isApplyButtonEnabled() {
	return getApplyButton().isEnabled();
}
public WebElement getPlaceOrderButton() {
	return driver.findElement(PlaceOrder);
}
public boolean isPlaceOrderButtonEnabled() {
	return getPlaceOrderButton().isEnabled();
}
}
