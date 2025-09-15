package com.demoqa.testCases;

import org.testng.annotations.Test;

import com.demoqa.pageObject.CheckBoxClass;
import com.demoqa.pageObject.HomePage;

public class TC002HandlingCheckBox extends BaseTest{

	@Test
	void clickingCheckBoxes() {
		
		HomePage hp=new HomePage(driver);
		hp.click_tagElements();
		
		CheckBoxClass cb=new CheckBoxClass(driver);
		cb.clickCheckBox();
		cb.clickBtnExpandAll();
		cb.selectCheckbox();
	}
}
