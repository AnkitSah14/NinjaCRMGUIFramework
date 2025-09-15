package MyTestNgPractice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class IretryPractice {
	
	@Test(retryAnalyzer = com.ninza.crm.listernerutility.IRetryAnalyzerImplementation.class)
	public void Test01() {
		
		System.out.println("Hii");
		
		Assert.assertEquals("HDFC", "HGFD");
		
		
	}

}
