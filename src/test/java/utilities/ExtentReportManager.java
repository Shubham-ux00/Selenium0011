package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestNGListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import basetest.basetest;

public class ExtentReportManager implements ITestListener {

	public ExtentSparkReporter sparkReporter ;
	public ExtentReports extent ;
	public ExtentTest Test ;
	
	String repname ;
	
	
	  public void onStart(ITestContext testContext) {
		  
		  String timeStamp = new SimpleDateFormat ("yyyy.MM.dd.HH.mm.ss").format(new Date());
		  
		  repname = "Test-Report" + timeStamp + ".html";
		  sparkReporter = new ExtentSparkReporter(".\\reports\\" + repname);
		  
		  sparkReporter.config().setDocumentTitle("Opencart Automation Report");
		  sparkReporter.config().setReportName("opencart Functional Tetsing");
		  sparkReporter.config().setTheme(Theme.DARK);
		  
		  extent = new ExtentReports();
		  extent.attachReporter(sparkReporter);
		  extent.setSystemInfo("Application" , "opencart");
		  extent.setSystemInfo("Module", "Admin");
		  extent.setSystemInfo("Sub Module" , "Customers");
		  extent.setSystemInfo("User Name" , System.getProperty("user.name"));
		  extent.setSystemInfo("Enviornment", "QA");
		  
		  String os = testContext.getCurrentXmlTest().getParameter("os");
		  extent.setSystemInfo("Operating System" , os);
		  
		  
		  String browser = testContext.getCurrentXmlTest().getParameter("browser");
		  extent.setSystemInfo("Browser", browser);
		  
		  List<String> includedGroups  = testContext.getCurrentXmlTest().getIncludedGroups();
		  if(!includedGroups.isEmpty()) {
			  extent.setSystemInfo("Groups", includedGroups.toString());
			  
		  }
		  
		  
		  
	  }
	  
	  public void onTestSuccess(ITestResult result) {
		  
		   Test = extent.createTest(result.getTestClass().getName());
		   Test.assignCategory(result.getMethod().getGroups());     // to display groups in report
		   Test.log(Status.PASS,result.getName()+"got successfully executed");	  
	  }
	
	
	
	
	
	
		  public void onTestStart(ITestResult result) {
			  
			  
			  
			  
		    // not implemented
		  }
		  public void onTestFailure(ITestResult result) {
		   
			Test = extent.createTest(result.getTestClass().getName());
			Test.assignCategory(result.getMethod().getGroups());
			
			Test.log(Status.FAIL,result.getName() + "got Failed");
			Test.log(Status.INFO, result.getThrowable().getMessage());
			
			try {
				
				String imgPATH = new basetest().CaptureScreenshots(result.getName());
				Test.addScreenCaptureFromPath(imgPATH);	
				
			}
			
			catch(IOException e1 )
			{
				e1.printStackTrace();
			}
		  
			
		
			
			  
		  }
		  public void onTestSkipped(ITestResult result) {
		    // not implemented
		  }

		 
		  public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		    // not implemented
		  }

		  
		  public void onTestFailedWithTimeout(ITestResult result) {
		    onTestFailure(result);
		  }

		 
		  public void onFinish(ITestContext testcontext) {
		    extent.flush();
			
		    String pathOfExtentReport = System.getProperty("user.dir") + "\\reports\\" +repname;
		    
		    File extentReport = new File(pathOfExtentReport);
		    
		    try {
				  Desktop.getDesktop().browse(extentReport.toURI());
			  }
		    catch ( IOException e)
		    {
		    	e.printStackTrace();
		    }
			  
		  }
		  
		 
		}

	
	

