package com.ninza.crm.listernerutility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class IRetryAnalyzerImplementation implements IRetryAnalyzer {
	
	int count=0;
	
	int limitcount=5;

	@Override
	public boolean retry(ITestResult result) {
		
		 
		if(count<limitcount) {
			
			count++;
			
			return true;
		}
		
		return false;
	}
	
	

}
