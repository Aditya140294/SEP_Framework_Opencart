package com.qa.opencart.tests;

import java.util.Base64;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constants.AppConctants;
import com.qa.opencart.listners.ReportListners;

@Listeners(ReportListners.class)
public class LoginPageTest extends BaseTest {
	
 
    
	@Test
	
	public void getpageTitle() {
		String title=loginpage.getLoginPageTitle();
		Assert.assertEquals(title,AppConctants.LOGIN_PAGE_TITAL);
	}

	@Test
	public void geturl() {
		String url=loginpage.getCurrentUrl();
		Assert.assertTrue(url.contains("login"));
	}

	@Test(priority = Integer.MAX_VALUE)
	public void loginTC() {
		String titel=loginpage.doLogin(prop.getProperty("username"),prop.getProperty("password"));
		System.out.println(titel);
	}
}
