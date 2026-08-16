package com.ninza.crm.campaigntest;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.ninza.crm.generic.fileutility.ExcelFileUtility;
import com.ninza.crm.generic.webdriverutility.JavaUtility;
import com.ninza.crm.objectrepository.CampaignPage;
import com.ninza.crm.objectrepository.CreateCampaignsPage;
import com.ninza.crm.objectrepository.HomePage;
import com.ninza.crm.objectrepository.LoginPage;

public class CreateCampaignWithExpectedDateTest 
{
public static void main(String[] args) throws IOException,ParseException {

// Read the data from json File
// Step 1.Create a java representation of physical file
	
FileReader fr = new FileReader("./src/test/resources/jsondata.json");

// Step 2. create the object of JSONparser and use parse method to pass the

// object of physical file

JSONParser jp = new JSONParser();

Object javaObject = jp.parse(fr);

// Step 3. Convert java object to Json by Downcasting

JSONObject obj = (JSONObject) javaObject;

// Step 4.Read data using get()

String BROWSER = obj.get("browser").toString();

String URL = obj.get("url").toString();

String USERNAME = obj.get("username").toString();

String PASSWORD = obj.get("password").toString();

// excel file

// Step 1. create the object of excel file utility

ExcelFileUtility ex = new ExcelFileUtility();

String campaignName = ex.toReadTheDataFromExcel("Campaigns",1, 0);

String targetSize = ex.toReadTheDataFromExcel("Campaigns", 1,1);

WebDriver driver = null;

ChromeOptions settings = new ChromeOptions();

Map<String, Object> prefs = new HashMap<>();
prefs.put("profile.password_manager_leak_detection", false);
settings.setExperimentalOption("prefs", prefs); 

if (BROWSER.equals("chrome")) {

	driver = new ChromeDriver(settings);
} 

else if (BROWSER.equals("edge")) 
{
 driver = new EdgeDriver();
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

CampaignPage cp=new CampaignPage(driver);

cp.getCreateCampaign().click();

// Create campaign with Mandatory fields

CreateCampaignsPage ccp = new CreateCampaignsPage(driver);

ccp.getCampaignName().sendKeys(campaignName);

ccp.getTargetSize().clear();

ccp.getTargetSize().sendKeys(targetSize);

// Get the date after 30 days

JavaUtility ju = new JavaUtility();

String expectedDate = ju.togetRequiredDate(30);

ccp.getExpectedCloseDate().sendKeys(expectedDate);

ccp.getCreateButton().click();

 //Verify the succesfull message

WebElement toastMsg = cp.gettoastMgs();

WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));

wait.until(ExpectedConditions.visibilityOf(toastMsg));

String msg = toastMsg.getText();

if (msg.contains("Successfully Added")) 

{
System.out.println("Campign created successfully so relax");
} 

else 

{
	System.out.println("Campign is not created");
}
}

}

