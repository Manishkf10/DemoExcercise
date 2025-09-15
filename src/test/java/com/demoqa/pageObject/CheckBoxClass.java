package com.demoqa.pageObject;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;

public class CheckBoxClass extends BasePage{

	public CheckBoxClass(WebDriver driver) {
		super(driver);
	}
//Locators
	@FindBy(xpath="//span[text()='Check Box']")
	WebElement checkBox;
	@FindBy(xpath="//button[@title=\"Expand all\"]/child::*")
	WebElement btn_expandAll;
	@FindBy(xpath="//span[@class=\"rct-checkbox\"]")
	List<WebElement> checkbox;
	
//Actions
	public void clickCheckBox() {
		checkBox.click();
	}
	public void clickBtnExpandAll() {
		btn_expandAll.click();
	}
	public void selectCheckbox() {
		System.out.println("Number of available check Boxes :"+checkbox.size());
		for(WebElement i:checkbox) {
		try {	i.click();
		}
		catch(Exception e) {
			e.getMessage();
		}
	}
	
}
}
