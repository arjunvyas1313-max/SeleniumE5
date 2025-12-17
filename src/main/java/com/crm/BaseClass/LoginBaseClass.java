package com.crm.BaseClass;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.crm.FileUtility.ReadLoginDataFromProperties;
import com.crm.Pom.LoginPage;

public class LoginBaseClass  {
	public static WebDriver  driver=null;
	
	
	
	@BeforeClass
	public void precondition() throws IOException 
	{
		String url = ReadLoginDataFromProperties.propertiesFile("url");
	
		String browser=ReadLoginDataFromProperties.propertiesFile("browser");
		
		
		if(browser.equalsIgnoreCase("chrome")) 
		{
			driver=new ChromeDriver();
		}else if(browser.equalsIgnoreCase("edge")) 
		{
			driver=new EdgeDriver();
		}else if(browser.equals("safari")) 
		{
			driver=new SafariDriver();
		}else if(browser.equalsIgnoreCase("firefox")) 
		{
			driver=new FirefoxDriver();
		}else if(browser.equalsIgnoreCase("internetExplorer")) 
		{
			driver=new InternetExplorerDriver();
		}else 
		{
			driver=new ChromeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
	
	}
	/*
	@BeforeMethod
	public void login() throws IOException 
	{
		String username = ReadLoginDataFromProperties.propertiesFile("username");
		String password=ReadLoginDataFromProperties.propertiesFile("password");
		LoginPage log=new LoginPage(driver);
		log.username(username);
		log.password(password);
		
	}*/
	
	
	@AfterMethod
	public void postCondition() 
	{
	//	driver.quit();
	}

}
