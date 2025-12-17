package com.crm.Pom;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	@FindBy(xpath = "//img[contains(@src,'/web/images/ohrm_branding')]")
	private WebElement imgedisplay;
	
	@FindBy(xpath = "//h5[text()='Login']")
	private WebElement nameLogin;
	
	@FindBy(xpath = "//p[text()='Username : Admin']")
	private WebElement usernameDataDis;
	
	@FindBy(xpath = "//p[text()='Password : admin123']")
	private WebElement userpasswordDataDis;
	
	@FindBy(xpath = "//a[@href='https://www.linkedin.com/company/orangehrm/mycompany/']")
	private WebElement linkedinVis ;
	
	@FindBy(xpath = "//a[@href='https://www.facebook.com/OrangeHRM/']")
	private WebElement facebookVis;
	@FindBy(xpath = "//a[@href='https://twitter.com/orangehrm?lang=en']")
	private WebElement twitterVis;
	@FindBy(xpath = "//a[@href='https://www.youtube.com/c/OrangeHRMInc']")
	private WebElement youtubevis;
	
	@FindBy(xpath = "(//img[@alt='orangehrm-logo'])[2]")
	private WebElement sideLogoHRM;
	
	
	
	
	
	
	@FindBy(xpath = "//input[@name='username']")
	private WebElement txtusername;
	
	@FindBy(xpath = "//input[@name='password']")
	private WebElement txtpassword;
	
	@FindBy(css = "button[class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']")
	private WebElement btnloginButton;
	
	@FindBy(xpath = "//p[text()='Forgot your password? ']")
	private WebElement linkforgotLink;
	
	public LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public boolean isImageDisplay(WebDriver driver) 
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(19));
		wait.until(ExpectedConditions.visibilityOf(imgedisplay));
		return imgedisplay.isDisplayed();
		
	}
	public boolean isLoginNameisDisplayed() 
	{
//		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(19));
//		wait.until(ExpectedConditions.visibilityOf(nameLogin));
//		
	return	nameLogin.isDisplayed();
	}
	public boolean isUsernameDataDisplayed() 
	{
		return usernameDataDis.isDisplayed();
	}
	public boolean isUserPasswordDataDisplayed() 
	{
	   return userpasswordDataDis.isDisplayed();
		
	}
	public boolean isLinkedinDisplayed() 
	{
		return linkedinVis.isDisplayed();
	}
	public boolean isFacebookDisplayed() 
	{
		return facebookVis.isDisplayed();
	}
	public boolean isTwitterDisplayed() 
	{
		return twitterVis.isDisplayed();
	}
	public boolean isYoutubeDisplayed() 
	{
		return youtubevis.isDisplayed();
	}
	public boolean rightsideLogoHRM(WebDriver driver) 
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(19));
		wait.until(ExpectedConditions.visibilityOf(sideLogoHRM));
		return sideLogoHRM.isDisplayed(); 
	}
	
	
	
	
	
	public void username(String data) 
	{
		txtusername.sendKeys(data);
	}
	
	public WebElement username() 
	{
		//txtusername.clear();
		return txtusername;
	}
	public void password(String data) 
	{
		txtpassword.sendKeys(data);
		
	}
	
	public WebElement password() 
	{
	//	txtpassword.clear();
		return txtpassword;
	}
	public void loginbutton() 
	{
		btnloginButton.click();
	}
	public void forgotLink() 
	{
		linkforgotLink.click();
	}


}
