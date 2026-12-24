package Page_Object;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ElectronicsPricePage extends BasePage {
	
	public ElectronicsPricePage(WebDriver driver) {
		super(driver);
		
	}
	
	
	By price=By.xpath("//label[normalize-space()='$101 - $200']");
	
	public void clickPrice()
	{
		driver.findElement(price).click();
	}

	
}
