package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class myaccount extends baseclass {
	
 public myaccount(WebDriver driver)
 {
 
 super(driver);
 }

 
 @FindBy(xpath ="//h1[@text()='Accounts Overview']")
 WebElement msgHeading; 
 	@FindBy(xpath ="//a[@href='logout.htm']")
 	WebElement Logout;
 
 
 	
 	
 	public void LogoutFunction()
 	{
 		Logout.click();
 	}
 	
 	
 
 public boolean isMyaccountpageexists()
 {
	 
	 try {
		 return (msgHeading.isDisplayed());
	 }
	 catch (Exception e)
	 {
		 return false;
	 }
 }
 
 
}




