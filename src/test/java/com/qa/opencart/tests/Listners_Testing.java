package com.qa.opencart.tests;

import java.util.Base64;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.listners.ReportListners;

@Listeners(ReportListners.class)
public class Listners_Testing extends BaseTest {
	@Test
	public void titleValidation() {
		String title=loginpage.getLoginPageTitle();
		
		Assert.assertEquals("title", "");
	}
	
	

}
