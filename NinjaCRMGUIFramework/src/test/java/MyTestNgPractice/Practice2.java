package MyTestNgPractice;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.ninza.crm.generic.fileutility.PropertyFileUtility;
import com.ninza.crm.objectrepository.LoginPage;

public class Practice2 {
	
	   
	
	
	    @BeforeSuite
	    
	    public void suit() {
	    	
	    	System.out.println("suitrr");
	    }
	
	
		
		@BeforeMethod
		
		public void met1() {
			
			System.out.println("yesss met1");
		}
		
		
		@Test(enabled = false)
		
		public void test1() {
			
			System.out.println("tes1");
		}
		
		@Test(priority = 1)
		
		public void test2() {
			
			System.out.println("test2");
		}
		
		@AfterMethod
		
		public void after() {
			
			System.out.println("aftermet");
			
		
		}
		
		@AfterSuite
		
		public void aftsuit() {
			
			System.out.println("after suityy");
		}
     
		
		
	

}
