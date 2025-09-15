package com.demoqa.pageObject;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class TextBoxClass extends BasePage{
	
	
	
public TextBoxClass(WebDriver driver) {
		super(driver);
	}

	//Locators
	/*
	@FindBy()
	WebElement ;
	*/
	@FindBy(xpath="//span[text()='Text Box']")
	WebElement textBox;
	@FindBy(id="userName")
	WebElement userName;
	@FindBy(id="userEmail")
	WebElement userEmail;
	@FindBy(id="currentAddress")
	WebElement currentAddress;
	@FindBy(id="permanentAddress")
	WebElement permanentAddress;
	@FindBy(id="submit")
	WebElement btn_submit;
	@FindBy(id="output")
	WebElement output;
	
	
//Actions
	public void click_textBox() {
		textBox.click();
	}
	public void enter_userName(String s) {
		userName.sendKeys(s);
	}
	public void enter_userEmail(String s) {
		userEmail.sendKeys(s);
	}
	public void enter_currentAddress(String s) {
		currentAddress.sendKeys(s);
	}
	public void enter_permanentAddress(String s) {
		permanentAddress.sendKeys(s);
	}
	public void click_btn_submit() {
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn_submit);
		//btn_submit.click();
	}
	public String read_output() {
		return output.getText();
	}
	
	
}
