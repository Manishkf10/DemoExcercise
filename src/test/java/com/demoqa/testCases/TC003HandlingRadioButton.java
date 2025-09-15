package com.demoqa.testCases;

import java.util.Scanner;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.demoqa.pageObject.HomePage;
import com.demoqa.pageObject.RadioButtonClass;

public class TC003HandlingRadioButton extends BaseTest{
	
	@Test
	void selectingRadioButton() {
		HomePage hp=new HomePage(driver);
		hp.click_tagElements();
		
		RadioButtonClass rb=new RadioButtonClass(driver);
		rb.clickRadioOption();
		Scanner sc=new Scanner(System.in);
		System.out.println("Choose any one options of them");
		System.out.println("click '1'-->Yes and click '2'-->Impressive");
		int a=sc.nextInt();
		String result=null;
		if(a==1) {
			rb.clickRadioButton(0);
			result=rb.innerTextYes();
		}
		else if(a==2) {
			rb.clickRadioButton(1);
			result=rb.innerTextImpressive();
		}
		
		
		//validation
		System.out.println(result);
		if(result.equalsIgnoreCase(rb.aspectedResult()))
			Assert.assertEquals(true, true);
		else
			Assert.fail();
		
		
	}

}
