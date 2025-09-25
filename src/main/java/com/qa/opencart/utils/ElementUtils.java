package com.qa.opencart.utils;


import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class ElementUtils {
	private WebDriver driver;
    private Actions ac;
	public ElementUtils(WebDriver driver) {
		this.driver=driver;
		 ac=new Actions(driver);
	}


	public  void doClick(By locator) {
		getElement(locator).click();
	}


	public  void doSendKeys(By locator,String value) {
		getElement(locator).sendKeys(value);
	}

	public  WebElement getElement(By locator) {
		return driver.findElement(locator);


	}


	public String getText(By locaator) {
		return getElement(locaator).getText();
	}

//	public  boolean isElementDisplayed(By locator) {
//
//
//		try {							
//			return DisplayofElement.getElement(locator).isDisplayed();
//
//		} catch (NoSuchElementException e) {
//			return false;
//		}
//
//	}
//
	public boolean isElementEnabled(By locator) {
		return getElement(locator).isEnabled();
	}

	public boolean isElementSelected(By locator) {
		return getElement(locator).isSelected();
	}


	public String getAttribute(By locator,String attr) {
		return getElement(locator).getAttribute(attr);
	}

	public  String doGetAttribute(By locator,String attr) {
		return	getElement(locator).getAttribute(attr);

	}

	public  List<WebElement> dofindElements(By locator) {
		return driver.findElements(locator);

	}

	public  int doCheckSizeofList(By locator) {
		return dofindElements(locator).size();
	}


	public static void doPrintListElement(List<String> list) {
		for(String s:list) {
			System.out.println(s);
		}
	}

	public  List<WebElement> doFindelements(By locator) {
		return driver.findElements(locator);
	}

	public  List<String> doGetLinkText(By locator) {
		List<WebElement> wele=doFindelements(locator);
		List<String> linkTexts= new ArrayList<String>();
		for(WebElement ele:wele) {

			if(ele.getText().length()!=0) {
				String linkText=ele.getText();
				linkTexts.add(linkText);
			}


		}
		return linkTexts;	

	}



	public  void dosearch(By searchnamelocator,By search_result,String searchkey, String Searchmatch) throws InterruptedException {
		doSendKeys(searchnamelocator,searchkey);
		Thread.sleep(3000);
		List <WebElement>suggestionList =dofindElements(search_result);
		System.out.println(suggestionList.size());
		for(WebElement ele:suggestionList ) {
			String suggestion=ele.getText();
			System.out.println(suggestion);
			if(suggestion.contains(Searchmatch)) {
				ele.click();
				break;
			}

		}

	}
	
	
	private Select getSelect(By locator) {
		Select select=new Select(getElement(locator));
		return select;
	}

	public void selectDropdownValueByVisibleText(By locator,String text) {
		WebElement elm =getElement(locator);
		//Select sel =new Select(elm);		
		getSelect(locator).selectByVisibleText(text);

	}

	public  void selectDropdownValueByIndex(By locator,int index) {
//		WebElement elm =getElement(locator);
//		Select sel =new Select(elm);		
		getSelect(locator).selectByIndex(index);

	}

	public  void selectDropdownValueByvalue(By locator,String value) {
//		WebElement elm =getElement(locator);
//		Select sel =new Select(elm);		
		getSelect(locator).selectByValue(value);

	}
	public  int getDropdownValueCount(By locator) {
//		WebElement elm =getElement(locator);
//		Select sel =new Select(elm);
		return getSelect(locator).getOptions().size();
	}
	public  List<String> getDropdownOptions(By locator) {
//		WebElement ele =getElement(locator);
//		Select s =new Select(ele);
		List <WebElement>elem= getSelect(locator).getOptions();
		List<String> ddvalue=new ArrayList<String>();
		for(WebElement el: elem) {
			String option =el.getText();
			//System.out.println(option);
			ddvalue.add(option);

		}
		return ddvalue;
	}
	

	public  void selectDDValueWithoutSelectClass(By locator,String ddOption) {
		List<WebElement>webele=doFindelements(locator);

		for(WebElement elm:webele) {
			String value=elm.getText();
			System.out.println(value);
			if(value.contains(ddOption)) {
				elm.click();
				break;
			}
		}


	}
	
	
	public  void actionsMoveToElementAndClick(By locator1,By locator2,By locator3,By locator4) throws InterruptedException {	
		getElement(locator1).click();
		Thread.sleep(2000);
		ac.moveToElement(getElement(locator2)).perform();
		Thread.sleep(2000);
		ac.moveToElement(getElement(locator3)).perform();
		Thread.sleep(2000);
		getElement(locator4).click();


	}
	
	public String getTitleofPage() {
		String title =driver.getTitle();
		System.out.println(title);
		return title;
	}

	public String getURLofPage() {
		String url =driver.getCurrentUrl();
		System.out.println(url);
		return url;
	}


}


