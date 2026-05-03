package pagePkg;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginPage {
WebDriver driver;
	
	//if we are not using pagefactory to locate element
	//By usernamefield=By.id("ulogin"); same for password and login button
	
	//if we are using pageFactory to find elements for locate we are using FindBy
	@FindBy(xpath="//*[@id=\"user-name\"]")
	WebElement sdusername;
	
	@FindBy(xpath="//*[@id=\"password\"]")
	WebElement sdpassword;
	
	@FindBy(xpath="//*[@id=\"login-button\"]")
	WebElement sdloginbutton;
	
	//for initializing instance variables
	
	public loginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);//for initializing all  the elements details
	}
	
	public void setValues(String username,String pswd)
	{
		sdusername.clear();
		sdusername.sendKeys(username);
		sdpassword.clear();
		sdpassword.sendKeys(pswd);
		
	}
	
	public void loginClick()
	{
		sdloginbutton.click();
	}
	

}
