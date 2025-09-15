package com.demoqa.pageObject;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class ButtonsClass extends BasePage{
	
	public ButtonsClass(WebDriver driver) {
		super(driver);
	}
	
	Actions act;
	
//Locators
	@FindBy(xpath="//span[text()='Buttons']")
	WebElement buttonsOption;
	@FindBy(id="doubleClickBtn")
	WebElement doubleClickBtn;
	@FindBy(id="rightClickBtn")
	WebElement rightClickBtn;
	@FindBy(xpath="//button[text()='Click Me']")
	WebElement normalClick;
	@FindBy(xpath="//div/p")
	List<WebElement> results;
	
//Actions
	public void clickButtonsOption() {
		((JavascriptExecutor)driver).executeScript("arguments[0].click()",buttonsOption);
	}
	public void clickDoubleClickBtn() {
		act=new Actions(driver);
		act.doubleClick(doubleClickBtn).perform();;
		
	}
	
	public void clickRightClickBtn() {
		
		act=new Actions(driver);
		act.contextClick(rightClickBtn).perform();
	}
	public void clickNormalClick() {
		act= new Actions(driver);
		act.click(normalClick).perform();
	}
	public void getResults() {
	
		for(WebElement e:results) {
			
			System.out.println(e.getText());
		}
	}
	
}
