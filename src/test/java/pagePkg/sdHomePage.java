package pagePkg;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class sdHomePage {
	WebDriver driver;



	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/span")
	WebElement texthome;
	
	@FindBy(tagName="a")
	List<WebElement> li;
	
	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/div/span/select")
	WebElement dropdown;
	
	@FindBy(id="add-to-cart-sauce-labs-backpack")
	WebElement buttonEnable;

	public sdHomePage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	
	public String textVerify()
	{
		
		//assertion from test class
    String s= texthome.getText();//string value is returning
    return s;

	}
	
	public int countVerify()
	{
		
		//assertion from test class
    int c= li.size();//string value is returning
    return c;

	}
	
	public void DropdownName(String drop)
	{
		
		
		Select dp=new Select(dropdown);
		
		dp.selectByValue(drop);
		
	}
	
	public boolean AddtoCart()
	{
		
		
		boolean button=buttonEnable.isEnabled();
		
		return button;
		
		
	}
	public String AddtoCarttext()
	{
		
		
		String str=buttonEnable.getText();
		
		return str;
		
		
		
	}
	
	public  void AddtoCartClick() throws InterruptedException
	{
		Thread.sleep(2000);
		
		buttonEnable.click();
		
		
		
}
	
	



}
