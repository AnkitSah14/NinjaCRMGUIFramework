package com.ninza.crm.baseclass;


import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import com.ninza.crm.generic.fileutility.ExcelFileUtility;
import com.ninza.crm.generic.fileutility.PropertyFileUtility;
import com.ninza.crm.generic.webdriverutility.JavaUtility;
import com.ninza.crm.generic.webdriverutility.WebDriverUtility;
import com.ninza.crm.objectrepository.HomePage;
import com.ninza.crm.objectrepository.LoginPage;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class BaseClass {
	
	  public PropertyFileUtility pf = new PropertyFileUtility();
	  
	  public WebDriver driver = null;
	  
	  public ExcelFileUtility ex=new ExcelFileUtility();
	  
	  public JavaUtility jlip=new JavaUtility();
	  
	  public WebDriverUtility Wlib=new WebDriverUtility();
	  
	  public static WebDriver Sdriver = null; //for listener purpose


 
  @BeforeMethod (groups = {"Smoke","Regression"})
  public void beforeMethod() throws IOException {
	  
	  System.out.println("login");
	  
	  String URL = pf.toGetDataFromProperties("url");
	  
	  String USERNAME = pf.toGetDataFromProperties("username");
	  
	  String PASSWORD = pf.toGetDataFromProperties("password");
	  
	  LoginPage lp = new LoginPage(driver);

	  lp.loginIntoApp(URL, USERNAME, PASSWORD);
	  
	  
  }

  @AfterMethod (groups = {"Smoke","Regression"})
  public void afterMethod() {
	  
	  System.out.println("logout");
	  
		HomePage hp = new HomePage(driver);
		
		hp.logout();

  }
  
//  @Parameters("Browser")
  @BeforeClass (groups = {"Smoke","Regression"})
  public void beforeClass() throws IOException {
	  
	    System.out.println("Launch the browser");

		// get the values
		String BROWSER = pf.toGetDataFromProperties("browser");
		
//		WebDriverManager.edgedriver().setup();
//		
//		WebDriverManager.chromedriver().setup();
		
				
		ChromeOptions settings = new ChromeOptions();
		
		Map<String, Object> prefs = new HashMap<>();
		
	    prefs.put("profile.password_manager_leak_detection", false);
	    
	    settings.setExperimentalOption("prefs", prefs);  

		if (BROWSER.equalsIgnoreCase("chrome")) {

			driver = new ChromeDriver(settings);
		} 

		else if (BROWSER.equalsIgnoreCase("edge")) 
		{
		 driver = new EdgeDriver();
		} 

		else if (BROWSER.equalsIgnoreCase("firefox")) 
		{
		 driver = new FirefoxDriver();
		}
		
		Sdriver=driver;

  }

  @AfterClass (groups = {"Smoke","Regression"})
  public void afterClass() {
	  
	  System.out.println("close browser");
	  
	  driver.quit();

  }

  @BeforeTest (groups = {"Smoke","Regression"})
  public void beforeTest() {
	  
	  System.out.println("Pre-condition for parallel execution");

  }

  @AfterTest (groups = {"Smoke","Regression"})
  public void afterTest() {
	  
	  System.out.println("Post-condition for parallel execution");

  }

  @BeforeSuite (groups = {"Smoke","Regression"})
  public void beforeSuite() {
	  
	  System.out.println("Connect the database");

  }

  @AfterSuite (groups = {"Smoke","Regression"})
  public void afterSuite() {
	  
	  System.out.println("disconnect the database");

  }

}
