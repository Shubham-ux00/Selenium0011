 package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class accountRegistration extends baseclass {

	public accountRegistration(WebDriver driver)
	{
		super(driver);
	}
	
		@FindBy(xpath="//input[@id='customer.firstName']")
		WebElement FirstName;
		@FindBy(xpath="//input[@id='customer.lastName']")
		WebElement LastName ;
		@FindBy(xpath="//input[@id='customer.address.street']")
		WebElement Street ;
		@FindBy(xpath="//input[@id='customer.address.city']")
		WebElement City ;
		@FindBy(xpath="//input[@id='customer.address.state']")
		WebElement State ;
		@FindBy(xpath="//input[@id='customer.address.zipCode']")
		WebElement Zipcode ;
		@FindBy(xpath="//input[@id='customer.phoneNumber']")
		WebElement Phonenumber ;
		@FindBy(xpath="//input[@id='customer.ssn']")
		WebElement SSN ;
		@FindBy(xpath="//input[@id='customer.username']")
		WebElement Username ;
		@FindBy(xpath="//input[@id='customer.password']")
		WebElement Password ;
		@FindBy(xpath="//input[@id='repeatedPassword']")
		WebElement RepeatedPassword ;
		@FindBy(xpath="//input[@value='Register']")
		WebElement ClickButton ;
		
		
		
		
		
		@FindBy(xpath="//h1[normalize-space()='Welcome 104']")
		WebElement Message ;
		
		
		
		
		
		
		
		
		public void SetFirstName01 (String fname)
		{
			FirstName.sendKeys(fname);		
			
		}
		public void SetLastName (String Lname)
		{
			LastName.sendKeys(Lname);
			
		}
		
		public void  setAddress (String Street01 )
		{
			Street.sendKeys(Street01);
			
		}
		
		public void setcity (String City01)
		{
			City.sendKeys(City01);		
		}
			
		public void setState (String State01)
		{
			State.sendKeys(State01);
			
		}
		public void setZipcode (String PIN)
		{
			Zipcode.sendKeys(PIN);
			
		}
		public void Setphonenumber (String PhoneNumber)
		{
			Phonenumber.sendKeys(PhoneNumber);
			
		}
		public void setSSN (String SPIN)
		{
			SSN.sendKeys(SPIN);
			
		}
		public void setUserName (String USNAME)
		{
			Username.sendKeys(USNAME);
			
		}
		public void SetPassword (String PASS)
		{
			Password.sendKeys(PASS);
			
		}

		public void Setrepetedpassword (String Pass01)
		{
			RepeatedPassword.sendKeys(Pass01);
			
		}
		
		public void SetClick()
		{
			ClickButton.click();
			
		}
		
		
		
		
		
	 public String GetWelcome()
	 {
		 try {
			 return ( Message.getText()); }
		 catch (Exception e) {
			 return (e.getMessage());
		 }
		 
		 
	 }

		
		
		
		

}


