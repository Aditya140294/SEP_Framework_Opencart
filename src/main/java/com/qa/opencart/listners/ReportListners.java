package com.qa.opencart.listners;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class ReportListners implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println(result.getName()+"+++++++++++++++++++++++++");
	}
	
	
	public void onTestFailure(ITestResult result) {
		
	}
}
