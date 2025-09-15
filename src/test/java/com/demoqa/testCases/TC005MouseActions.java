package com.demoqa.testCases;

import org.checkerframework.common.subtyping.qual.Bottom;
import org.testng.annotations.Test;

import com.demoqa.pageObject.ButtonsClass;
import com.demoqa.pageObject.HomePage;

public class TC005MouseActions extends BaseTest{

	@Test
	void varifingMouseActions() {
		
		HomePage hp= new HomePage(driver);
		hp.click_tagElements();
		
		ButtonsClass btn=new ButtonsClass(driver);
		btn.clickButtonsOption();
		btn.clickDoubleClickBtn();
		btn.clickRightClickBtn();
		btn.clickNormalClick();
		btn.getResults();
		
	}
}
