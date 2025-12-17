package com.crm.Listeners;

import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.crm.BaseClass.LoginBaseClass;

public class ExtentReportsForTestCases extends LoginBaseClass implements ITestListener{
	public static ExtentSparkReporter spark=null;
	public static ExtentReports report=null;
	public static ExtentTest test=null;
	
	@Override
	public void onTestStart(ITestResult result) {
	String name=result.getMethod().getMethodName();
	Reporter.log(name+" is onTestStart",true);
	//CreateTestCase and Attach Details
	  test=report.createTest(name);
	
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String name=result.getMethod().getMethodName();
	//	Reporter.log(name+" is onTestSuccess",true);
		test.log(Status.PASS,name+" is Pass");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String date=LocalDateTime.now().toString().replace(':','-');
		String name=result.getMethod().getMethodName();
		String daynamicName=name+date;
		
		try 
		{
			Thread.sleep(1000);
			
		}catch(InterruptedException e) 
		{
			e.printStackTrace();
		}
		//Reporter.log("onTestFailure",true);
		TakesScreenshot ts=(TakesScreenshot)driver;
		
		String from=ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(from);
		test.log(Status.FAIL,name+" test is Fail");
//		File from=ts.getScreenshotAs(OutputType.FILE);
//		File to=new File(".\\src\\test\\resources\\ScreenShot_11_12_25\\"+daynamicName+".png");
//		try {
//			FileHandler.copy(from, to);
//		} catch (IOException e) {
//		
//			e.printStackTrace();
//		}
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String name=result.getMethod().getMethodName();
	//	Reporter.log(name+" is onTestSkipped",true);
		test.log(Status.SKIP,name+" is Skip");
	}

	@Override
	public void onStart(ITestContext context) {
		Reporter.log("onStart",true);
		//ExtentSparkReporter
		spark=new ExtentSparkReporter(".\\src\\test\\resources\\Reports\\LoginModule"+".html");
		 //configure ExtentSparkReporter
		 spark.config().setDocumentTitle("OrangeHRM");
		 spark.config().setReportName("Arjun");
		 spark.config().setTheme(Theme.DARK);
		 //create object for ExtentReports
		  report=new ExtentReports();
	    //set system cofiguration for ExtentReports
		 report.setSystemInfo("System Brand", "Lenovo");
		 report.setSystemInfo("OS","windows-11");
		 report.setSystemInfo("Browser", "Chrome-111");
		 //attch ExtentSparkReporter to the ExtentReports 
		 report.attachReporter(spark);
		
			}

	@Override
	public void onFinish(ITestContext context) {
		Reporter.log("onFinish",true);
		report.flush();
	}

}
