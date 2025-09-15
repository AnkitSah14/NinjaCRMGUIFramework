package com.ninza.crm.producttest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.ninza.crm.generic.fileutility.ExcelFileUtility;
import com.ninza.crm.generic.fileutility.PropertyFileUtility;
import com.ninza.crm.generic.webdriverutility.JavaUtility;
import com.ninza.crm.generic.webdriverutility.WebDriverUtility;
import com.ninza.crm.objectrepository.CreateProductsPage;
import com.ninza.crm.objectrepository.HomePage;
import com.ninza.crm.objectrepository.LoginPage;
import com.ninza.crm.objectrepository.ProductsPage;

public class CreateProductWithMandatoryFieldTest 
{
public static void main(String[] args) throws IOException,InterruptedException {
// Properties file
// Step 1. Create the object of property file utility
	
	PropertyFileUtility pf = new PropertyFileUtility();
// get the values
String BROWSER =pf.toGetDataFromProperties("browser");

String URL = pf.toGetDataFromProperties("url");

String USERNAME =pf.toGetDataFromProperties("username");

String PASSWORD =pf.toGetDataFromProperties("password");

// generate Random number

JavaUtility ju = new JavaUtility();

int ranNum = ju.getRandomNumber();
// Read the data from excel sheet

ExcelFileUtility eu = new ExcelFileUtility();

String productName = eu.toReadTheDataFromExcel("Campaigns",1, 0) + ranNum;

String qty = eu.toReadTheDataFromExcel("Campaigns", 1, 1);

String price = eu.toReadTheDataFromExcel("Campaigns", 1,2);

WebDriver driver = null;
// launch the browser

ChromeOptions settings = new ChromeOptions();

Map<String, Object> prefs = new HashMap<>();
prefs.put("profile.password_manager_leak_detection", false);
settings.setExperimentalOption("prefs", prefs); 

if (BROWSER.equals("edge")) 
{
driver = new EdgeDriver();
} 

else if (BROWSER.equals("chrome")) 
{
driver = new ChromeDriver(settings);
} 

else if (BROWSER.equals("firefox"))

{
driver = new FirefoxDriver();
}
// Navigate and Login in to the application
LoginPage lp = new LoginPage(driver);

lp.loginIntoApp(URL, USERNAME, PASSWORD);

// Click on product link
HomePage hp = new HomePage(driver);

hp.getProductLink().click();

// click add product button
ProductsPage pp = new ProductsPage(driver);

pp.getCreatePage().click();

// Create product

CreateProductsPage cpp = new CreateProductsPage(driver);

cpp.getProductName().sendKeys(productName);

WebElement quantity = cpp.getQuantity();

Thread.sleep(2000);

quantity.clear();

quantity.sendKeys(qty);

WebElement pricepp = cpp.getPrice();

Thread.sleep(2000);

pricepp.clear();

pricepp.sendKeys(price);

WebDriverUtility wdu = new WebDriverUtility();

wdu.dropDownByindex(cpp.getProductCategory(), 3);

wdu.dropDownByindex(cpp.getVendorId(), 2);

cpp.getAddProductButton().click();

Thread.sleep(1000);
// Verify the succesfull message

WebElement toastMsg = cpp.getToastMsg();

WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));

wait.until(ExpectedConditions.visibilityOf(toastMsg));

String msg = toastMsg.getText();

if (msg.contains("Successfully Added")) 
{
System.out.println("product created successfully");
} 

else 
{
System.out.println("product is not created");
}

driver.quit();
}


}
