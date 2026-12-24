package testCases;

import org.testng.annotations.Test;

import Page_Object.ElectronicsPage;
import Page_Object.HomePage;
import Page_Object.LoginPage;
import testBase.BaseClass;

public class ElectronicFilter_TC002  extends BaseClass{
	
	@Test(groups="Regression")
	public void verifyfilter()
	{
		
		logger.info("***** Starting ElectronicFilter_TC002 *****");
		LoginPage login = new LoginPage(driver);
		login.login(p.getProperty("Email"), p.getProperty("Password") );
		
		HomePage hp=new HomePage(driver);
		hp.clickShopnow();
		
		
		ElectronicsPage ep=new ElectronicsPage(driver);
		ep.clickTVFilter();
		
		
		
	}

}
