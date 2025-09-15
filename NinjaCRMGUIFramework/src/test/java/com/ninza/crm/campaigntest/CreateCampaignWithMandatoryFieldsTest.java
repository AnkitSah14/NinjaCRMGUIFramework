package com.ninza.crm.campaigntest;

import java.io.IOException;
import java.time.Duration;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.ninza.crm.generic.fileutility.ExcelFileUtility;
import com.ninza.crm.generic.fileutility.PropertyFileUtility;
import com.ninza.crm.objectrepository.CampaignPage;
import com.ninza.crm.objectrepository.CreateCampaignsPage;
import com.ninza.crm.objectrepository.HomePage;
import com.ninza.crm.objectrepository.LoginPage;

public class CreateCampaignWithMandatoryFieldsTest {
	
public static void main(String[] args) throws EncryptedDocumentException, IOException {
	
// Properties file
// Step 1. Create the object of property file utility
	
PropertyFileUtility pf = new PropertyFileUtility();

// get the values
String BROWSER =pf.toGetDataFromProperties("browser");

String URL = pf.toGetDataFromProperties("url");

String USERNAME =pf.toGetDataFromProperties("username");

String PASSWORD =pf.toGetDataFromProperties("password");

// excel file
// Step 1. create the object of excel file utility

ExcelFileUtility ex = new ExcelFileUtility();

String campaignName = ex.toReadTheDataFromExcel("Campaigns",1,0);

String targetSize = ex.toReadTheDataFromExcel("Campaigns",1,1);

WebDriver driver = null;

// launch the browser

if (BROWSER.equals("edge")) 
{
driver = new EdgeDriver();

} 

else if (BROWSER.equals("chrome")) 

{
driver = new ChromeDriver();
} 

else if (BROWSER.equals("firefox")) 

{
driver = new FirefoxDriver();
}
// Navigate and Login in to the application

LoginPage lp = new LoginPage(driver);


lp.loginIntoApp(URL, USERNAME, PASSWORD);

// Click on campaign link in home page

HomePage hp = new HomePage(driver);

hp.getCampaignLink().click();

// Click on create campaign

CampaignPage cp = new CampaignPage(driver);

cp.getCreateCampaign().click();

// Create campaign with Mandatory fields

CreateCampaignsPage ccp = new CreateCampaignsPage(driver);

ccp.getCampaignName().sendKeys(campaignName);

ccp.getTargetSize().clear();

ccp.getTargetSize().sendKeys(targetSize);

ccp.getCreateButton().click();

// Verify the succesfull message

WebElement toastMsg = cp.gettoastMgs();

WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));

wait.until(ExpectedConditions.visibilityOf(toastMsg));

String msg = toastMsg.getText();

if (msg.contains("Successfully Added")) 
	
{
System.out.println("Campign created successfully");
} 

else 

{
System.out.println("Campign is not created");
}

}
}
