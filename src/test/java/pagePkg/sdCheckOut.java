package pagePkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class sdCheckOut {
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/span")
	WebElement checktext;

	@FindBy(id="first-name")
	WebElement firstname;
	
	@FindBy(id="last-name")
	WebElement lastname;
	
	@FindBy(id="postal-code")
	WebElement postal;
	
	@FindBy(id="continue")
	WebElement continueButton;
	
	@FindBy(id="finish")
	WebElement finishButton;
	
	public sdCheckOut(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public String VerifyCheckText()
	{
		String d=checktext.getText();
		return d;
		
	}
	
	public void setValues(String fname,String lname,String zipcode )
	{
		firstname.sendKeys(fname);
		lastname.sendKeys(lname);
		postal.sendKeys(zipcode);
		
	}
	
	public void continueClick()
	{
		continueButton.click();
	}

	public void finishClick()
	{
		finishButton.click();
	}

}
