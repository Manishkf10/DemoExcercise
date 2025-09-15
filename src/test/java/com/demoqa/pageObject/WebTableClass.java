package com.demoqa.pageObject;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class WebTableClass extends BasePage{

	public WebTableClass(WebDriver driver) {
		super(driver);
	}
	
//Locators
	@FindBy(xpath="//span[text()='Web Tables']")
	WebElement webTable;
	@FindBy(id="addNewRecordButton")
	WebElement btnAll;
	@FindBy(id="firstName")
	WebElement firstName;
	@FindBy(id="lastName")
	WebElement lastName;
	@FindBy(id="userEmail")
	WebElement userEmail;
	@FindBy(id="age")
	WebElement age;
	@FindBy(id="salary")
	WebElement salary;
	@FindBy(id="department")
	WebElement department;
	@FindBy(id="submit")
	WebElement submit;
	@FindBy(xpath="//div[@class='rt-tr-group']/div/div[1]")
	List<WebElement> atualFirstName;
	
	
	
	
//Actions
	public void clickWebTableOption() {
		webTable.click();
	}
	public void clickBtnAll() {
		((JavascriptExecutor)driver).executeScript("arguments[0].click()",btnAll );
		
	}
	public void enterFirstName(String s) {
		firstName.sendKeys(s);
	}
	public void enterLastName(String s) {
		lastName.sendKeys(s);
	}
	public void enterUserEmail(String s) {
		userEmail.sendKeys(s);
	}
	public void enterAge(String s) {
		age.sendKeys(s);
	}
	public void enterSalary(String s) {
		salary.sendKeys(s);
	}
	public void enterDepartment(String s) {
		department.sendKeys(s);
	}
	public void clickSubmit() {
		submit.click();
	}
	public boolean getAtualFirstName(String s) {
		boolean result=false;
		for(WebElement e:atualFirstName) {
//			System.out.println(s);
//			System.out.println(e.getText());
//			System.out.println();
			if(e.getText().equalsIgnoreCase(s)) {
				result=true;break;
			}             
		}
		return result;
	}
	}
	
