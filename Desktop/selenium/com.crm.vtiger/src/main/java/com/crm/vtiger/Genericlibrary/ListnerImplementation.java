package com.crm.vtiger.Genericlibrary;

import java.io.File;
import java.io.IOException;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.google.common.io.Files;

public class ListnerImplementation extends BaseClass implements ITestListener{
	ExtentReports reports;
	
	ExtentTest test;
	@Override
	public void onTestStart(ITestResult result) {
		String methodname = result.getName();
		test = reports.createTest(methodname);
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodname = result.getName();
		test.log(Status.PASS, methodname+"----->pass");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String name = result.getName();
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./Screenshot/"+name+".png");
		
		try {
			Files.copy(src, dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		test.log(Status.FAIL,name+"--->failed");
	}
	

	@Override
	public void onTestSkipped(ITestResult result) {
		String name = result.getName();
		test.log(Status.SKIP, name+"skipped");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		JavaUtility ju = new JavaUtility();
		String dateandTime = ju.getdateandTime("dd-MM-yyyy hh-mm-ss");
		ExtentSparkReporter report = new ExtentSparkReporter("./Extentreports/report"+dateandTime+".html");
		report.config().setDocumentTitle("Vtiger Report");
		report.config().setReportName("Execution document");
		report.config().setTheme(Theme.DARK);
	//	ExtentReports er = new ExtentReports();		declare globally so that we commented it.
		 reports = new ExtentReports();//obj for extentreports to access non static method.
		 reports.attachReporter(report);
		 reports.setSystemInfo("url", "http://localhost:8888");
		 reports.setSystemInfo("os", "windows");
		 reports.setSystemInfo("browse", "chrome");
		 reports.setSystemInfo("testengineer", "nizami");
		 
		 
		 
	}

	@Override
	public void onFinish(ITestContext context) {
		reports.flush();
	}
	
	

}
