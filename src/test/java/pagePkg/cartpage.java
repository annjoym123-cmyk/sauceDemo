package pagePkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class cartpage {
	WebDriver driver;



	@FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a")
	WebElement shoppingcart;
	@FindBy(xpath="/html/body/div/div/div/div[2]/div/div[1]/div[3]/div[2]/div[2]/button")
	WebElement removetext;
	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/span")
	WebElement yourtext;
	@FindBy(id="continue-shopping")
	WebElement continueshop;
	@FindBy(id="checkout")
	WebElement checkout;
	
	
	
	
	public cartpage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public  void myCartClick()
	{
	
		
		shoppingcart.click();
		
	}
	public String removeText() 
	{
	
		String s=removetext.getText();
		return s;
		
	}
	
	public String yourText() 
	{
	
		String y=yourtext.getText();
		return y;
		
	}
	
	public  boolean continueShoppping()
	{
	
		
		boolean p=continueshop.isDisplayed();
		return p;
		
	}
	
	public  void checkOutClick()
	{
	
		
		checkout.click();
		
	}
	
	

}
