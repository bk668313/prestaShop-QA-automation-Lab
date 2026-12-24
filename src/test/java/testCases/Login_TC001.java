package testCases;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import Page_Object.BasePage;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.time.Duration;

import Page_Object.LoginPage;
import testBase.BaseClass;

public class Login_TC001 extends BaseClass  {

	

	 @Test(priority = 1)
	public void verifyValidLogin() {

		  logger.info("***** Starting Valid Login Test *****");
		  
          LoginPage login = new LoginPage(driver);
          login.login(p.getProperty("Email"), p.getProperty("Password") );
        

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        boolean loginFormClosed = wait.until(ExpectedConditions.invisibilityOfElementLocated(org.openqa.selenium.By.xpath(
                                "//button[normalize-space()='Login']")));

        Assert.assertTrue(loginFormClosed,"Login was not successful");
         System.out.println("Valid login test passed");
    }
}
/*
    @Test(priority = 2)
    public void verifyInvalidLogin() {

        LoginPage login = new LoginPage(driver);

        login.login(p.getProperty("Email"), p.getProperty("Password") );

        Assert.assertTrue(login.isLoginPageDisplayed(),
                "Login page should remain displayed");

        System.out.println("Invalid login test executed");
    }
}
*/
