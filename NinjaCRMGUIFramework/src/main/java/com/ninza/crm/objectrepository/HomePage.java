package com.ninza.crm.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ninza.crm.generic.webdriverutility.WebDriverUtility;

public class HomePage {
	
	WebDriver driver;
	
	WebDriverUtility wLib=new WebDriverUtility();
	
    public HomePage(WebDriver driver) {
		
		this.driver=driver;
		
		PageFactory.initElements(driver, this);
	}

	@FindBy(linkText="Campaigns")
	private WebElement campaignLink;
	
	@FindBy(linkText="Contacts")
	private WebElement contactLink;
	
	@FindBy(linkText = "Products")
	private WebElement productLink;

	@FindBy(linkText="Leads")
	private WebElement leadsLink;
	
	@FindBy(linkText="Opportunities")
	private WebElement opportunitiesLink;
	
	@FindBy(linkText="Quotes")
	private WebElement quotesLink;
	
	@FindBy(linkText = "Purchase Order")
	private WebElement purchaseOrderLink;
	
	@FindBy(xpath = "//div[@role='alert']")
	private WebElement toastMsg;

	@FindBy(xpath = "//button[@aria-label='close']")
	private WebElement closeToastMsgBtn;
	
	
	@FindBy(className = "user-icon")
	private WebElement userIcon;
	
	@FindBy(xpath = "//div[text()='Logout ']")
	private WebElement logoutBtn;
	
	
	public WebElement getCampaignLink() {
		return campaignLink;
	}
	

	public WebElement getContactLink() {
		return contactLink;
	}

	public WebElement getLeadsLink() {
		return leadsLink;
	}

	public WebElement getOpportunitiesLink() {
		return opportunitiesLink;
	}
	
	public WebElement getProductLink() {
		return productLink;
		}


	public WebElement getQuotesLink() {
		return quotesLink;
	}
	
	public WebElement getPurchaseOrderLink() {
		return purchaseOrderLink;
		}
	
	public WebElement getUserIcon() {
		return userIcon;
	}

	public WebElement getLogoutBtn() {
		return logoutBtn;
	}
	
	public WebElement getToastMsg() {
		return toastMsg;
	}

	public WebElement getCloseToastMsgBtn() {
		return closeToastMsgBtn;
	}
	
	
	
	public void logout() {
		
		Actions action=new Actions(driver);
		
		action.moveToElement(userIcon).perform();
		
		action.moveToElement(logoutBtn).click().perform();
		
	}
	
//	public void logout() {
//		wLib.mouseHoverOnWebelement(driver, userIcon);
//		wLib.mouseHoverOnWebelement(driver, logoutBtn);
//		driver.quit();
//		}

	

}
