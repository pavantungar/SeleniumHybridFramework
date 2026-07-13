package com.automation.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
	 public static ExtentReports getExtentReport() {

	        ExtentSparkReporter spark =
	                new ExtentSparkReporter("reports/AutomationReport.html");

	        ExtentReports extent = new ExtentReports();

	        extent.attachReporter(spark);

	        extent.setSystemInfo("Project Name", "Selenium Hybrid Framework");
	        extent.setSystemInfo("Tester", "Pavan");
	        extent.setSystemInfo("Environment", "QA");
	        extent.setSystemInfo("Browser", "Chrome");

	        return extent;
	 }
}
