package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginPage extends baseclass{
	
	public loginPage(WebDriver driver) {
		super(driver);
		
	}

	
	@FindBy(xpath="//input[@name='username']")
	WebElement username;
	
	@FindBy(xpath="//input[@type='password']")
	WebElement password;
	
	
	@FindBy(xpath="//input[@type='submit']")
	WebElement LoginButton;
	
	



public void clickusername(String username1)
{
	username.sendKeys(username1);
}

public void clickpassword(String pass1)
{
	password.sendKeys(pass1);
}



public void clickonLogin()
{
	LoginButton.click();
}

}



