package testPkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import basePkg.sdBasePage;
import utilityPkg.Execlutilities;
import utilityPkg.configReader;


public class sdLoginTest extends sdBasePage {
	@Test(priority=1)
	public void loginTest()
	{
		//test=extent.createTest("LoginValidation");
		String un=configReader.getProperty("username");
		String pa=configReader.getProperty("password");
		login.setValues(un,pa);//method calling here from values
		login.loginClick();
		
		String currentTitle=driver.getTitle();
		String expTitle="Swag Labs";
		Assert.assertEquals(currentTitle, expTitle);
		
	}
	@DataProvider(name="logindata")
	public Object[][] getData() throws Exception
	{
		String path="C:\\Users\\sojic\\OneDrive\\Documents\\Book1.xlsx";
		return Execlutilities.getTestData(path, "sheet1");
	}
	
	@Test(priority=0,dataProvider="logindata")
	public void logininvalidTest(String username,String password)
	{
		//test=extent.createTest("InvaidLoginValidation");
		login.setValues(username,password);
		login.loginClick();
		
		
		
		
		System.out.println("Executed "+ username);
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlContains("inventory"));
		String currentUrl=driver.getCurrentUrl();
		System.out.println("Redirected to "+currentUrl);
		Assert.assertEquals(currentUrl, "https://www.saucedemo.com/inventory.html","Login may have failed for "+username);
	}
	

}
