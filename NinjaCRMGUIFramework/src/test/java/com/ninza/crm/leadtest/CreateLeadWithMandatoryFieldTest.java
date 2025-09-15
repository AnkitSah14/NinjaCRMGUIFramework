package com.ninza.crm.leadtest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Set;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CreateLeadWithMandatoryFieldTest {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		FileInputStream fs = new FileInputStream("./src/java/resources/commondata.properties");
		
		Properties pf=new Properties();
		
		pf.load(fs);
				
		String BROWSER=pf.getProperty("browser");
		
		String URL=pf.getProperty("url");
		
		String USERNAME=pf.getProperty("username");
		
		String PASSWORD=pf.getProperty("password");
		
		WebDriver driver=null;
		
		FileInputStream fs1=new FileInputStream("./resources/LeadData.xlsx");
		
		Workbook wb=WorkbookFactory.create(fs1);
		
		String LeadStatus=wb.getSheet("LeadSheet").getRow(1).getCell(0).getStringCellValue();
		
		String LeadName=wb.getSheet("LeadSheet").getRow(1).getCell(1).getStringCellValue();
		
		String Company=wb.getSheet("LeadSheet").getRow(1).getCell(2).getStringCellValue();
		
		String LeadSource=wb.getSheet("LeadSheet").getRow(1).getCell(3).getStringCellValue();

		String Industry=wb.getSheet("LeadSheet").getRow(1).getCell(4).getStringCellValue();

		String Phone=wb.getSheet("LeadSheet").getRow(1).getCell(5).getStringCellValue();

		if(BROWSER.equals("edge")) {
			
			driver=new EdgeDriver();
		}
		
		else if(BROWSER.equals("chrome")){
			
			driver=new ChromeDriver();
			
		}
		
		else if(BROWSER.equals("firefox")) {
			
			driver=new FirefoxDriver();
		}
		
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get(URL);
		
		
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		
		driver.findElement(By.linkText("Leads")).click();
		
		driver.findElement(By.xpath("//span[text()='Create Lead']")).click();
		
		driver.findElement(By.name("leadStatus")).sendKeys(LeadStatus);
		
		driver.findElement(By.name("name")).sendKeys(LeadName);
		
		driver.findElement(By.name("company")).sendKeys(Company);
		
		driver.findElement(By.name("leadSource")).sendKeys(LeadSource);
		
		driver.findElement(By.name("industry")).sendKeys(Industry);
		
		driver.findElement(By.name("phone")).sendKeys(Phone);

		driver.findElement(By.xpath("//*[name()='svg' and @data-icon='plus']")).click();
		
		String parentwindowid=driver.getWindowHandle();
		
	    Set<String> allwindowids=driver.getWindowHandles();
	    
	    allwindowids.remove(parentwindowid);
	    		    
	    
	    for(String x:allwindowids) {
	    	
	    	driver.switchTo().window(x);
	    }
	    
	    driver.findElement(By.xpath("//button[@onclick=\"selectCampaign('CAM00001', 'Campaigntest')\"]")).click();

         
	    driver.switchTo().window(parentwindowid);
	    
	    
	    driver.findElement(By.xpath("//button[text()='Create Lead']")).click();
	    
	    Thread.sleep(5000);
	    
	    driver.findElement(By.xpath("//td[text()='MotoG']/..//i[@title='Delete']")).click();
		
	    Thread.sleep(5000);
	    
		driver.findElement(By.xpath("//input[@value='Delete']")).click();

	}

}
