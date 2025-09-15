package com.demoqa.pageObject;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{

	public HomePage(WebDriver driver) {
		super(driver);
	}
	
//Locators
	/*
	@FindBy()
	WebElement ;
	*/
	
	@FindBy(xpath="//h5[text()='Elements']/parent::*/parent::*")
	WebElement tagElements;
	
	
	
	
//Actions
	public void click_tagElements() {
	((JavascriptExecutor)driver).executeScript("arguments[0].click();", tagElements);
		
	}
}
