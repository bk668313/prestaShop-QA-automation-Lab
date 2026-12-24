package testCases;

import org.testng.annotations.Test;

import Page_Object.AddToCartPage;
import Page_Object.ElectronicsPage;
import Page_Object.ElectronicsPricePage;
import Page_Object.HomePage;
import Page_Object.LoginPage;
import testBase.BaseClass;

public class AddToCart_TC004 extends BaseClass {
	
	@Test(groups="Sanity")
	public void verifyfilterByPrice()
	{
		
		logger.info("***** Starting AddToCart_TC004 *****");
		LoginPage login = new LoginPage(driver);
		login.login(p.getProperty("Email"), p.getProperty("Password") );
		
		HomePage hp=new HomePage(driver);
		hp.clickShopnow();
		
		
		ElectronicsPage ep=new ElectronicsPage(driver);
		ep.clickTVFilter();
		
		ElectronicsPricePage epp=new ElectronicsPricePage(driver);
		epp.clickPrice();
		
		AddToCartPage adc=new AddToCartPage(driver);
		adc.clickAddToCart();
		
		logger.info("***** End AddToCart_TC004 *****");

}
}

