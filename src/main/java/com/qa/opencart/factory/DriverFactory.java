package com.qa.opencart.factory;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import com.qa.opencart.AppErrors.AppError;

import com.qa.opencart.exceptions.BrowserException;


public class DriverFactory {

	WebDriver driver;
	public static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<WebDriver>();

	Properties prop;
	/**
	 * 
	 * @param browsername
	 * @return
	 */
	public WebDriver initWebDriver(Properties prop1) {
		
		String browsername= prop1.getProperty("browser");

		switch(browsername.toLowerCase().trim()) {
		case "chrome":
			driver =new ChromeDriver();
			break;

		case "firefox":
			driver =new FirefoxDriver();
			break;
		case "edge":
			driver=new EdgeDriver();
			break;
		case "safari":
			driver=new SafariDriver();
			break;
		default:

			throw new BrowserException(AppError.INVALID_BROWSER_ERROR);

		}
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get(prop.getProperty("url"));
		return driver;

	}
	
	public static WebDriver getDriver() {
		return tlDriver.get();
	}
       public Properties initProp() {
    	   prop= new Properties();
    	   try {
			FileInputStream ip=new FileInputStream("./src/test/resource/config/config.properties");
			prop.load(ip);
			
		   } catch (FileNotFoundException e) {
			e.printStackTrace();
		   } catch (IOException e) {
			
			e.printStackTrace();
		}
    	   return prop;
    	   
       }

       
       public void getScreenshot() {
    	   File src =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
    	   
    	   

    	   
       }


}
