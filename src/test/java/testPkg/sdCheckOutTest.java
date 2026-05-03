package testPkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basePkg.sdBasePage;

public class sdCheckOutTest extends sdBasePage {

	
	
	@Test(priority=12)
	public void testTextCheck()
	{
		//myHomePage home=new myHomePage(driver);
		String actualText=checkout.VerifyCheckText();
		System.out.println(actualText);
		Assert.assertEquals(actualText, "Checkout: Your Information");
	
			
			
	}
	
	@Test(priority=13)
	public void testvalues()
	{
		//myHomePage home=new myHomePage(driver);
		checkout.setValues("Anu","dil","L5G4R6");
	
			
			
			
	}
	@Test(priority=14)
	public void testContinue()
	{
		//myHomePage home=new myHomePage(driver);
		checkout.continueClick();
	
			
			
	}
	
	@Test(priority=15)
	public void testFinish()
	{
		//myHomePage home=new myHomePage(driver);
		checkout.finishClick();
	
			
			
	}
	
	
}
