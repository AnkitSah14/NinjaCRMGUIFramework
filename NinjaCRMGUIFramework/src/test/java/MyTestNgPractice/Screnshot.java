package MyTestNgPractice;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.OutputType;

import org.openqa.selenium.io.FileHandler;


import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Screnshot {

	public static void main(String[] args) throws IOException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		Date date=new Date();
		
		String d=date.toString().replace(" ","_").replace(":","_");
		
		
		
		driver.get("https://www.facebook.com/");
		
		TakesScreenshot sc=(TakesScreenshot)driver;
		
		File Src=sc.getScreenshotAs(OutputType.FILE);
		
		File Dst=new File("./Screenshot/WorkingWithTakesScreenShot"+d+".png");
		
		FileHandler.copy(Src, Dst);
		
	
		
		
		
		

		
		
		

	}

}
