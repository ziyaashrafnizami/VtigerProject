package com.crm.vtiger.Genericlibrary;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.crm.vtiger.ObjectRepository.HomePage;
import com.crm.vtiger.ObjectRepository.LoginPage;

public class BaseClass {
	public static WebDriver driver;
	FileUtils f = new FileUtils();
	SeleniumUtility sutil = new SeleniumUtility();
	
	@BeforeSuite
	public void databaseConnected() {
		Reporter.log("database is Connected",true);
	}
	@BeforeTest
	public void launchBrowser() throws IOException {
		 driver = new ChromeDriver();
		
		//SeleniumUtility sutil = new SeleniumUtility();//we created separate method for to maximize browser so we create object
		sutil.maximizeBrowser(driver);
		
		sutil.implicitWait(driver);//to implicit wait for calling method and used it.
		
		String URL = f.readDataFromProperty("url");
		sutil.navigateToUrl(driver, URL);
		Reporter.log("browser is launch sccessfully",true);
	}
	@BeforeMethod
	public void loginToVtiger() throws IOException {
		LoginPage lp = new LoginPage(driver);
		String un = f.readDataFromProperty("username");
		String pw = f.readDataFromProperty("password");
		lp.login(driver,un,pw);
		Reporter.log("logged in successfully",true);
		
	}
	@AfterMethod
	public void loqoutFromVtiger() {
		HomePage hp = new HomePage(driver);
		hp.loqout(driver);
		Reporter.log("logedd out scessfully",true);
	}
	@AfterTest
	public void closeBrowser() {
	//	SeleniumUtility sutil = new SeleniumUtility();we declare global so we ignore this line.
		sutil.closeBrowser(driver);
		Reporter.log("browser close sccessfully",true);
	}
	@AfterSuite
	public void databaseDisConnection() {
		Reporter.log("database is disconnect sccessfully",true);
	}
	
}
