package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import basetest.basetest;
import pageObjects.loginPage;
import pageObjects.myaccount;
import utilities.DataProviders;

public class LoginDDT extends basetest {
	
	
	@Test (dataProvider ="LoginData", dataProviderClass=DataProviders.class , groups ="Master")
	public void LoginTest(String username , String password , String exp)  {
		
		
			
		loginPage obj4 = new loginPage(driver);
		obj4.clickusername(username);
		obj4.clickpassword(password);
		obj4.clickonLogin();
		
		
		
		// My account page
		
		myaccount mc = new myaccount(driver);
	boolean check1=	 mc.isMyaccountpageexists();
	if(exp.equalsIgnoreCase("Valid"))
	{
		System.out.println("Working Fine");
	}
	}
}
	
		
	
	
	


