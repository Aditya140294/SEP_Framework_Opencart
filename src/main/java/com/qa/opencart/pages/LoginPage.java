package com.qa.opencart.pages;

import java.awt.DisplayMode;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.opencart.utils.ElementUtils;

public class LoginPage {
	
	private WebDriver driver;
	private ElementUtils eleUtil;
	
	private By username=By.id("input-email");
	private By password=By.id("input-password");
	private By loginBtn=By.xpath("//input[@class=\"btn btn-primary\"]");
	private By forgotPassBtn=By.linkText("");
	
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		eleUtil=new ElementUtils(driver);
		
	}
	
	public String getLoginPageTitle() {
		 return eleUtil.getTitleofPage();
		
//		String pageTitle =driver.getTitle();
//	    System.out.println("Current page title is : "+pageTitle);
//	    return pageTitle;
	}
	
	
	public String getCurrentUrl() {
		return eleUtil.getURLofPage();
		
//		String currentURL=driver.getCurrentUrl();
//		System.out.println("Current Page URL is : "+currentURL);
//		return currentURL;
	}
	
	public boolean isForgotPassLinkAvailable() {
		
		boolean displaystatus =driver.findElement(forgotPassBtn).isDisplayed();
		System.out.println(displaystatus);
		return displaystatus;
	}
	
	public String doLogin(String userN,String pass) {
		
		
		
		eleUtil.doSendKeys(username, userN);
		eleUtil.doSendKeys(password, pass);
	
//		driver.findElement(username).sendKeys(userN);
//		driver.findElement(password).sendKeys(pass);
		driver.findElement(loginBtn).click();
		eleUtil.doClick(loginBtn);
		//return driver.getTitle();
		return eleUtil.getTitleofPage();
		
		
	}
	
	
}
