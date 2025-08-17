package pageObjects;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class homepage  extends baseclass {
	
	
	public homepage(WebDriver driver)
	{
		super(driver);
	

}
	
	@FindBy(xpath="//a[@href='register.htm']")
	WebElement register;
	
	
	
	
	
	
	public void clickonRegistration()
	{
		register.click();
	}
	
	
	
}