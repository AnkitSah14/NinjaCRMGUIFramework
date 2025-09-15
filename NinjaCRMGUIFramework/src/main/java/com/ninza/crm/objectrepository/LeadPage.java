package com.ninza.crm.objectrepository;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class LeadPage {
	
    WebDriver driver;
	
	public LeadPage(WebDriver driver) 
	
	{
		
	this.driver = driver;
	
	PageFactory.initElements(driver, this);
	
	}

}
