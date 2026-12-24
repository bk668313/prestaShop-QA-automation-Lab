package Page_Object;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{

	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
	
	
	 @FindBy(xpath = "//input[@type='email']")
	    WebElement email;

	    @FindBy(xpath = "//input[@type='password']")
	    WebElement password;

	    @FindBy(xpath = "//input[@type='checkbox']")
	    WebElement rememberMe;

	    @FindBy(xpath = "//button[normalize-space()='Login']")
	    WebElement loginButton;

	    public void enterEmail(String mail) {
	        email.sendKeys(mail);
	    }

	    public void enterPassword(String pwd) {
	        password.sendKeys(pwd);
	    }

	    public void clickRememberMe() {
	        if (!rememberMe.isSelected()) {
	            rememberMe.click();
	        }
	    }

	    public void clickLogin() {
	        loginButton.click();
	    }

	    public boolean isLoginPageDisplayed() {
	        return email.isDisplayed()
	                && password.isDisplayed()
	                && loginButton.isDisplayed();
	    }

	    public void login(String mail, String pwd) {
	        enterEmail(mail);
	        enterPassword(pwd);
	        clickLogin();
	    }
	}
	
	
	
	

