package com.crm.vtiger.Genericlibrary;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

/**
 * @author PC User
 * this class is a generic class which is having generic method to basic operations of selenium like maximizebrowser,implicit wait,
 * navigateTourl,close browser.
 */
public class SeleniumUtility {

	/**
	 * this method is generic method it's is used to maximize the browser
	 * @param driver
	 */
	public void maximizeBrowser(WebDriver driver) {
		driver.manage().window().maximize();
		
	}
	/**
	 * this method is generic method it's is used to add implicitly wait for all findelement and findelements method
	 * @param driver
	 */
	public void implicitWait(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}
	/**
	 * this method is generic method it's is used to navigate to particular application through url.
	 * @param driver
	 * @param URL
	 */
	public void navigateToUrl(WebDriver driver,String URL) {
		driver.get(URL);
	}
	/**
	 * this method is generic method it's is used to perform mousehover on element which is present in the homepage where loqout is present.
	 * @param driver
	 * @param element
	 */
	public void mousehover(WebDriver driver,WebElement element) {
		Actions a = new Actions(driver);
		a.moveToElement(element).perform();
	}
	/**
	 * this method is generic method it's is used to close the browser.
	 * @param driver
	 */
	public void closeBrowser(WebDriver driver) {
		driver.quit();
	}
	
	public void selectOptionByValue(WebElement driver,String value) {
		Select s = new Select(driver);
		s.selectByValue(value);
	}
	public void selectOptionByVisibleText(WebElement driver,String visibletext) {
		Select s = new Select(driver);
		s.selectByVisibleText(visibletext);
	}
	

}
