package FunctionalTesting;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.BaseClass.LoginBaseClass;
import com.crm.FileUtility.ReadFromExcelForLogin;
import com.crm.Pom.LoginPage;
@Listeners(com.crm.Listeners.ExtentReportsForTestCases.class)

public class Login extends LoginBaseClass {
	
	@Test(priority = 1)
	public void tc_001() 
	{
		LoginPage log=new LoginPage(driver);
		boolean output=log.username().isEnabled();
		assertTrue(output,"username is disabled and defect is found ");
	}
	
	@Test(priority = 2)
	public void tc_002() throws EncryptedDocumentException, IOException, InterruptedException 
	{
		LoginPage log=new LoginPage(driver);
		
		
		String wrongUser=ReadFromExcelForLogin.readExcel(1,0,"login");
		String wrongPassword=ReadFromExcelForLogin.readExcel(1, 1, "login");
		
		Thread.sleep(2000);
		
		
		log.username(wrongUser);
		log.password(wrongPassword);
		log.loginbutton();
		
		List<WebElement> errorBox=driver.findElements(By.xpath("//div[contains(@class,'oxd-alert-content ')]"));
		assertFalse(errorBox.isEmpty(),"Login is successfull defect  found");
		
		
	}
	


}
