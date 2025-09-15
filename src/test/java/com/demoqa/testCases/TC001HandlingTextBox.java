package com.demoqa.testCases;

import static org.testng.Assert.assertEquals;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.demoqa.pageObject.HomePage;
import com.demoqa.pageObject.TextBoxClass;

public class TC001HandlingTextBox extends BaseTest{
	
	@Test(groups =  "Sanity")
	void textBoxHandling() {
		HomePage hp=new HomePage(driver);
		hp.click_tagElements();
		
		TextBoxClass tb=new TextBoxClass(driver);
		tb.click_textBox();
		String name=rendomString(8);
		tb.enter_userName(name);
		tb.enter_userEmail(name+"@gmail.com");
		tb.enter_currentAddress(rendomString(20));
		tb.enter_permanentAddress(rendomString(25));
		tb.click_btn_submit();
		System.out.println(tb.read_output());
		if(tb.read_output().toLowerCase().contains(name.toLowerCase())) 
			Assert.assertEquals(true, true);
		else
			Assert.fail();
		
		
	}

}
