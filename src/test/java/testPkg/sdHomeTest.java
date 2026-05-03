package testPkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basePkg.sdBasePage;

public class sdHomeTest extends sdBasePage {
	@Test(priority=2)
	public void testText()
	{
		//test=extent.createTest("TextValidation");
		String actualText=home.textVerify();
		System.out.println(actualText);
		Assert.assertEquals(actualText, "Products");
	
			
	}
	
	@Test(priority=3)
	public void testLinkCount()
	{
		//test=extent.createTest("CountValidation");
		int count=home.countVerify();
		System.out.println("Link count "+count);
		
	
			
	}
	
	@Test(priority=3)
	public void nameTest()
	{
		//test=extent.createTest("DropDownTest");
		home.DropdownName("lohi");
		
	}
	
	@Test(priority=4)
	public void EnableTest()
	{
		//test=extent.createTest("EnableTest");
		boolean t=home.AddtoCart();
		System.out.println(t);
		Assert.assertEquals(t, true);
		
	}
	@Test(priority=5)
	public void AddtextTest()
	{
		//test=extent.createTest("Text Test");
		String str=home.AddtoCarttext();
		System.out.println(str);
		Assert.assertEquals(str,"Add to cart");
		
	}
	
	@Test(priority=6)
	public void AddClickTest() throws InterruptedException
	{
		//test=extent.createTest("click Test");
		home.AddtoCartClick();
		
		
	}
	
	
	

}
