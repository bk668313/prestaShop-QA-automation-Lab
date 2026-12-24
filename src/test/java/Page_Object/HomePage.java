package Page_Object;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.By;
import java.time.Duration;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }
    
    By shopnow=By.xpath("//a[@title='Shop Electronics']");
    
    
    
    public void clickShopnow()
    {
    	driver.findElement(shopnow).click();
    }
    
    
    
    
    
}