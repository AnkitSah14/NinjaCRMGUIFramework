package com.ninza.crm.listernerutility;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.ninza.crm.baseclass.BaseClass;

public class ListenerImplementation implements ITestListener,ISuiteListener {
	
	ExtentReports report=new ExtentReports();
	
	ExtentTest test;

	@Override
	public void onStart(ISuite suite) {
				
		Date date=new Date();
			
		String d=date.toString().replace(" ","_").replace(":","_");
		
		ExtentSparkReporter spark=new ExtentSparkReporter("./ExtentReport/Report_" +d+ ".html");
		
		spark.config().setDocumentTitle("CRM Report");
		
		spark.config().setReportName("Ninza CRM Report");
		
		spark.config().setTheme(Theme.DARK);
		
		report.attachReporter(spark);
		
		report.setSystemInfo("Browser", "Edge");
		
		report.setSystemInfo("OS","Window 10");
		
	}

	@Override
	public void onFinish(ISuite suite) {
		
		System.out.println("Report Backup");
		
		report.flush();
		
	}

	@Override
	public void onTestStart(ITestResult result) {
		
		String methodName=result.getMethod().getMethodName();
				
		test=report.createTest(methodName);
		
		test.log(Status.INFO, methodName+ "Execution started");
	
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		
		String methodName=result.getMethod().getMethodName();
		
		System.out.println(methodName+"Execution Success");
		
		test.log(Status.PASS, methodName+ "Exection Success");
	
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
		String methodName=result.getMethod().getMethodName();
		
		test.log(Status.FAIL, methodName+ "Execution Fail");
		
        Date date=new Date();
		
		String d=date.toString().replace(" ","_").replace(":","_");
		
		TakesScreenshot sc=(TakesScreenshot)BaseClass.Sdriver;
		
		String Src=sc.getScreenshotAs(OutputType.BASE64);
		
		test.addScreenCaptureFromBase64String(Src,methodName+"_"+date);
		
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		
		String methodName=result.getMethod().getMethodName();
				
		test.log(Status.SKIP, methodName+ "Execution Skipped");
		
	}
	
	

}
