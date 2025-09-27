package com.crm.vtiger.organization;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.crm.vtiger.Genericlibrary.BaseClass;
import com.crm.vtiger.Genericlibrary.FileUtils;
import com.crm.vtiger.Genericlibrary.JavaUtility;
import com.crm.vtiger.Genericlibrary.ListnerImplementation;
import com.crm.vtiger.ObjectRepository.HomePage;
import com.crm.vtiger.ObjectRepository.OrganizationPage;
@Listeners(ListnerImplementation.class)
public class CreateOrganizationTest extends BaseClass {//whenever we add Test at the last in the class its meaven test case.
	
	@Test
	public void createOrg() throws EncryptedDocumentException, IOException {
		HomePage hp = new HomePage(driver);
		hp.clickonOrganization(driver);
		OrganizationPage op = new OrganizationPage(driver);
		FileUtils f = new FileUtils();
		JavaUtility ju = new JavaUtility();
		int random = ju.getRandom(25);
		String name = f.readDataFromExcel("Sheet1", 1, 1);
		op.create(driver, name+""+random, "Engineering");
		
	}
	@Test
	public void intentionallyFail() {
		Assert.fail();
	}

}
