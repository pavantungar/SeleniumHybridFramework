package com.automation.listeners;

import org.testng.ITestListener;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.automation.reports.ExtentManager;
import org.testng.ITestResult;

import com.automation.base.BaseClass;
import com.automation.utilities.ScreenshotUtil;

public class TestListener implements ITestListener {
	ExtentReports extent = ExtentManager.getExtentReport();
	ExtentTest test;
	
	@Override
	public void onTestStart(ITestResult result) {
	    test = extent.createTest(result.getName());
	}
	@Override
	public void onTestSuccess(ITestResult result) {
	    test.pass("Test Passed: " + result.getName());
	}
	
	@Override
	public void onTestFailure(ITestResult result) {
	    test.fail("Test Failed: " + result.getName());
	    ScreenshotUtil.captureScreenshot(BaseClass.driver, result.getName());
	}
	@Override
	public void onFinish(org.testng.ITestContext context) {
	    extent.flush();
	
    }
}