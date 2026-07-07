package utils;

import java.util.Set;

import org.openqa.selenium.WebDriver;

public class GenericUtils {
	WebDriver driver;
	public GenericUtils(WebDriver driver) {
		this.driver=driver;
	}
	
	public void SwitchToTab() {
		String parentWindow= driver.getWindowHandle();
		   Set<String> windows= driver.getWindowHandles();
		   for(String window:windows) {
			   if(window!=parentWindow)
				   driver.switchTo().window(window);
		   }
	}

}
