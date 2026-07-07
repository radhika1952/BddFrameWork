package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OfferPage {
	public WebDriver driver;
public OfferPage(WebDriver driver) {
	this.driver=driver;
}

By SearchField = By.id("search-field");
By ProductNameInTable = By.xpath("//table//tbody//tr[1]//td[1]");
By TopDealsLink = By.partialLinkText("Top Deals");

public void SearchInOffers(String name) {
	driver.findElement(SearchField).sendKeys(name);
}

public String GetProductNameInOffers() {
	return driver.findElement(ProductNameInTable).getText();
}

public void clickTopDeals() {
	driver.findElement(TopDealsLink).click();
}

}
