package MyTestNgPractice;

import java.sql.DriverManager;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

class Practice2{
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		driver.findElement(By.id("name")).sendKeys("Ankit");
		
		driver.findElement(By.id("email")).sendKeys("testankit14@gmail.com");
		
		driver.findElement(By.id("phone")).sendKeys("9304574286");
		
		driver.findElement(By.id("male")).click();
		
		driver.findElement(By.id("monday")).click();
		
		WebElement countryDropDown=driver.findElement(By.id("country"));
		
		 Select select=new Select(countryDropDown);
		 
		 select.selectByValue("canada");
		 
		 driver.findElement(By.id("alertBtn")).click();
		 
		 driver.switchTo().alert().accept();
		 
		 driver.quit();
		 
		
	}
	
}