package testcases;
import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import basetest.basetest;
import pageObjects.accountRegistration;
import pageObjects.homepage;
import pageObjects.myaccount;

public class TC001_AccountRehistration extends basetest {






	
	
	@Test (groups ="Master")
	
	public void verify_AccountRegistration() 
	{
	logger.info("**** Staring of the Test Cases ****");
	
	
	try {
	
	homepage Obj =new homepage(driver);
		Obj.clickonRegistration();
		logger.info("After Click on the registration");
		
		
		
		accountRegistration Obj1 =new accountRegistration(driver);
		
		Obj1.SetFirstName01(randomString().toUpperCase());
		Obj1.SetLastName(randomString());
		Obj1.setAddress("The 102");
		Obj1.setcity("Kolkata");
		Obj1.setState("Kolkata01");
		Obj1.setZipcode("1234");
		Obj1.Setphonenumber(randomStringnumber().toLowerCase()); 
		Obj1.setSSN("12345");
		Obj1.setUserName(randomString());
		Obj1.SetPassword("Posadmin@2");
		Obj1.Setrepetedpassword("Posadmin@2");
		Obj1.SetClick();
		
		logger.info("Expected validation message should come");	
		String str =Obj1.GetWelcome();
		Assert.assertEquals(str,"Welcome 104");
	}
	catch(Exception e) {
		logger.error("Test Failed");
		logger.debug("Debugs Logs");
		Assert.fail();
	}
	logger.info("**** test cases got finished ****");
}
}
	
	