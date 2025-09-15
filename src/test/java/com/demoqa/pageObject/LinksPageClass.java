package com.demoqa.pageObject;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LinksPageClass extends BasePage{

	public LinksPageClass(WebDriver driver) {
		super(driver);
	}
	
//Locators
	
		@FindBy(xpath="//span[text()='Links']")
		WebElement linksOption;
		@FindBy(xpath="//div[@id='linkWrapper']/p/a")
		List<WebElement> links;
		
		
//Actions
		public void linkTesting() {
			int brokenLink=0;
			int workingLink=0;
			System.out.println(links.size());
			for(WebElement e:links) {
				 String value=e.getAttribute("href");
				 //System.out.println(value);
				 
				 if(value==null ||value.isEmpty()||value.startsWith("javascript")) {
					System.out.println("skipping invalid links :"+value);
					brokenLink++;
					((JavascriptExecutor)driver).executeScript("arguments[0].style.border='3px solid red'", e);
					continue;
				 	}
				 	try {
				 		URL url=new URL(value);
				 		HttpURLConnection connect= (HttpURLConnection)url.openConnection();
				 		connect.connect();
				 		// System.out.println(connect.getResponseCode());
				 
				 		if(connect.getResponseCode()>=200 && connect.getResponseCode()<300) {
				 				((JavascriptExecutor)driver).executeScript("arguments[0].style.border='3px solid green'", e);
				 				workingLink++;
				 			}
				 		connect.disconnect();
				 		}
				 		catch(Exception ex) {
				 			ex.getMessage();
				 		}
				
			}
			System.out.println("Bad Links are:"+brokenLink);
			System.out.println("working links are :"+workingLink);
		}
		public void clickLinksOption() {
			((JavascriptExecutor)driver).executeScript("arguments[0].click()", linksOption);
			
		}
}
