package MyTestNgPractice;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AssertPractice {
	
	@Test
	
	public void test1() {
		
		String s="hhhh";
		
		Assert.assertNotNull(s);
		
		String g=null;
		
		Assert.assertNull(g);
		
		
		
	}

}
