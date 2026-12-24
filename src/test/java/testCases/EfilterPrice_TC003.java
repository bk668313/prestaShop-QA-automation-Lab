package testCases;

import org.testng.annotations.Test;

import Page_Object.ElectronicsPage;
import Page_Object.ElectronicsPricePage;
import Page_Object.HomePage;
import Page_Object.LoginPage;
import testBase.BaseClass;

public class EfilterPrice_TC003 extends BaseClass {
	
	@Test(groups="Regression")
	public void verifyfilterByPrice()
	{
		
		logger.info("***** Starting EfilterPrice_TC003 *****");
		LoginPage login = new LoginPage(driver);
		login.login(p.getProperty("Email"), p.getProperty("Password") );
		
		HomePage hp=new HomePage(driver);
		hp.clickShopnow();
		
		
		ElectronicsPage ep=new ElectronicsPage(driver);
		ep.clickTVFilter();
		
		ElectronicsPricePage epp=new ElectronicsPricePage(driver);
		epp.clickPrice();
		

}
}
