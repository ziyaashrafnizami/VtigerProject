package com.crm.vtiger.practice;

import org.testng.Reporter;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.crm.vtiger.Genericlibrary.BaseClass;

public class Demo extends BaseClass {
	
	@Test
	public void create() {
		Reporter.log("customer created",true);
	}

}
