package basetest;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import pageObjects.homepage;

public class basetest  { 
	public Properties p;
	public Logger logger;
	
	public static WebDriver driver;
	
	
	
	@BeforeClass( groups ={"Sanity","Master","Regression"})
	
	
	public void setup () throws IOException
	{ 	
		driver =new ChromeDriver();
		
		//Loading config.properties file
		FileReader file =new FileReader("./src//test//resources//config.properties");
		p= new Properties();
		p.load(file);
		logger = LogManager.getLogger(this.getClass());
		
		driver.get(p.getProperty("baseURL"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
	}


	

//@AfterClass()
//public void tewardown()
//{
//	driver.quit();
//}

public String randomString()
{
	
	String generatedstring = RandomStringUtils.randomAlphabetic(5);
	return generatedstring; }

public String randomStringnumber()
{
	
	String generatedstringnumber01 = RandomStringUtils.randomNumeric(5);
	return generatedstringnumber01;
}

public String randomStringnumberAlphanumeric()
{
	
	String generatedstringnumber02 = RandomStringUtils.randomAlphanumeric(5);
	return generatedstringnumber02;
}


public String CaptureScreenshots(String tName) throws IOException
{
	String timestamp = new SimpleDateFormat("YYMMDDHHMMSS").format(new Date());
	
	
	
	TakesScreenshot ts = (TakesScreenshot)driver;
	 File sourceFile  = ts.getScreenshotAs(OutputType.FILE);
	 
	 String TargetFilePath = System.getProperty("user.dir") + "\\screenshots\\" + tName + "_" + timestamp + ".png";
	 
	 File TargetFile = new File(TargetFilePath);
	 sourceFile.renameTo(TargetFile);
	 
	 return TargetFilePath;
	
}

}


 