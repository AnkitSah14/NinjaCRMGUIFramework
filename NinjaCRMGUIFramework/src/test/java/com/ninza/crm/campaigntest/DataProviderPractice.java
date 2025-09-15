package com.ninza.crm.campaigntest;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderPractice {
	
	
	@DataProvider
	
	public Object[][] loginDetails(){
		
		Object[][] obj=new Object[3][2];
		
		obj[0][0]="Pratiksha";
		
		obj[0][1]="Pratiksha@123";
		
		obj[1][0]="Pra";
		
		obj[1][1]="Prat@123a";
		
		obj[2][0]="Ank";
		
		obj[2][1]="Ank@123";
		
		return obj;
		
	}
	
	@Test(dataProvider="loginDetails")
	
	public void login(String un,String pwd) {
		
		System.out.println(un+"-----------"+pwd);
	}
	
}


