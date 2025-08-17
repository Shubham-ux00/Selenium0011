package testcases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import basetest.basetest;
import pageObjects.loginPage;
import pageObjects.myaccount;

public class LoginTest extends basetest { 
	
	@Test (groups ="Master")
	public void LoginTest() {
		
		try {
			
		loginPage obj4 = new loginPage(driver);
		obj4.clickusername(p.getProperty("username"));
		obj4.clickpassword(p.getProperty("Password"));
		obj4.clickonLogin();
		
		
		
		// My account page
		
		myaccount mc = new myaccount(driver);
	boolean check1=	 mc.isMyaccountpageexists();
	Assert.assertEquals(check1,false);
	}
	catch( Exception e)
		{
		Assert.fail();
		}
		

}
}