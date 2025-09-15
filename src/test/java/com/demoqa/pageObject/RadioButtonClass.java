package com.demoqa.pageObject;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RadioButtonClass extends BasePage{
	
	public RadioButtonClass(WebDriver driver) {
		super(driver);
	}
	
	

//Locator
	@FindBy(xpath="//span[text()='Radio Button']")
	WebElement radio;
	@FindBy(xpath="//input[@type='radio']")
	List<WebElement> btnRadio;
	@FindBy(xpath="//label[@for=\"yesRadio\"]")
	WebElement lableYes;
	@FindBy(xpath="//label[@for=\"impressiveRadio\"]")
	WebElement lableImpressive;
	@FindBy(xpath="//p[@class=\"mt-3\"]/span")
	WebElement result;
	
//Actions
	public void clickRadioOption() {
		radio.click();
	}
	public String innerTextYes() {
		return lableYes.getText();
	}
	public String innerTextImpressive() {
		return lableImpressive.getText();
	}
	public void clickRadioButton(int n) {
		
		 
			if(n==0) {
				((JavascriptExecutor)driver).executeScript("arguments[0].click()", btnRadio.get(0));
			}
			else if(n==1) {
				((JavascriptExecutor)driver).executeScript("arguments[0].click()", btnRadio.get(1));
			}
	}
	public String aspectedResult() {
		return result.getText();
	}
	
	
	
	
}
