package com.crm.vtiger.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.vtiger.Genericlibrary.SeleniumUtility;

public class HomePage {
	
	//declaration
	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement imgaddress;
	
	@FindBy(linkText="Sign Out")
	private WebElement sigout;
	
	@FindBy(linkText = "Organizations")
	private WebElement orgelement;
	
	@FindBy(linkText = "Contacts")
	private WebElement conelement;
	
	@FindBy(linkText = "Opportunities")
	private WebElement oppelement;
	
	//intialzation
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	//utilization
	public WebElement getImgaddress() {
		return imgaddress;
	}

	public WebElement getSigout() {
		return sigout;
	}
	public WebElement getOrgelement() {
		return orgelement;
	}
	public WebElement getConelement() {
		return conelement;
	}
	public WebElement getOppelement() {
		return oppelement;
	}
	
	//business logic
	public void loqout(WebDriver driver) {
		HomePage hp = new HomePage(driver);
		WebElement element = hp.getImgaddress();
		SeleniumUtility su = new SeleniumUtility();
		su.mousehover(driver, element);
		hp.getSigout().click();
	}
	public void clickonOrganization(WebDriver driver) {
		HomePage hp = new HomePage(driver);
		hp.getOrgelement().click();
	}
}
