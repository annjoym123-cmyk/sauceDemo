package testPkg;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import basePkg.sdBasePage;

public class sdCartTest extends sdBasePage {
	@Test(priority=7)
	public void myCartClickTest()
	{
			//test=extent.createTest("my cart click Test");
			cart.myCartClick();
			}
	
	
	
	@Test(priority=8)
	public void removeTextTest()
	{
		//test=extent.createTest("remove text Test");
		String str=cart.removeText();
		Assert.assertEquals(str, "Remove");
		
		
	}
	
	@Test(priority=9)
	public void yourTextTest()
	{
		//test=extent.createTest("your text Test");
		String ytr=cart.yourText();
		System.out.println(ytr);
		Assert.assertEquals(ytr, "Your Cart");
		
		
	}
	
	@Test(priority=10)
	public void continueTest()
	{
		//test=extent.createTest("button present Test");
		boolean sh =cart.continueShoppping();
		System.out.println(sh);
		Assert.assertEquals(sh,true);
		
		
	}
	
	@Test(priority=11)
	public void checkOutTest()
	{
			//test=extent.createTest("my cart click Test");
			cart.checkOutClick();
			}
	

}
