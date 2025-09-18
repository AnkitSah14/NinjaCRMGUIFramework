package CampaignTest;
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
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.ninza.crm.baseclass.BaseClass;
import com.ninza.crm.generic.fileutility.ExcelFileUtility;
import com.ninza.crm.generic.fileutility.PropertyFileUtility;
import com.ninza.crm.generic.webdriverutility.JavaUtility;
import com.ninza.crm.objectrepository.CampaignPage;
import com.ninza.crm.objectrepository.CreateCampaignsPage;
import com.ninza.crm.objectrepository.HomePage;
import com.ninza.crm.objectrepository.LoginPage;

@Listeners(com.ninza.crm.listernerutility.ListenerImplementation.class)

public class CreateCampaignTest extends BaseClass {
	
	@Test (groups = "Smoke")
	
	public void CreateCampaignWithMandatoryFieldsTest()throws IOException,ParseException {

			// Step 1. create the object of excel file utility

			String campaignName = ex.toReadTheDataFromExcel("Campaigns",1, 0);

			String targetSize = ex.toReadTheDataFromExcel("Campaigns", 1,1);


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
			
			//Verify the succesfull message

			WebElement toastMsg = cp.gettoastMgs();
			
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		
			wait.until(ExpectedConditions.visibilityOf(toastMsg));
			
			String msg = toastMsg.getText();
			
			System.out.println(msg);	

			Assert.assertEquals(msg, "Campaign Onion Successfully Added", "Here is wrong");
	        
			hp.getCloseToastMsgBtn().click();

	}

	
	@Test (groups = "Regression")
	
	public void CreateCampaignWithExpectedDateTest() throws IOException,ParseException {
		
		String campaignName = ex.toReadTheDataFromExcel("Campaigns",2, 0);

		String targetSize = ex.toReadTheDataFromExcel("Campaigns", 2,1);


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

		// Get the date after 30 days

		JavaUtility ju = new JavaUtility();

		String expectedDate = ju.togetRequiredDate(30);

		ccp.getExpectedCloseDate().sendKeys(expectedDate);

		ccp.getCreateButton().click();

		//Verify the succesfull message

		WebElement toastMsg = cp.gettoastMgs();
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	
		wait.until(ExpectedConditions.visibilityOf(toastMsg));
		
		String msg = toastMsg.getText();
		
		System.out.println(msg);	

		Assert.assertEquals(msg, "Campaign Ginger Successfully Added", "Here is wrong");
        
		hp.getCloseToastMsgBtn().click();


		
	}
	
}
