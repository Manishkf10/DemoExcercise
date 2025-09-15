package com.demoqa.testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.demoqa.pageObject.HomePage;
import com.demoqa.pageObject.WebTableClass;
import com.demoqa.utilities.ExcelDataProvider;

public class TC004HandlingWebTable extends BaseTest{

	WebTableClass table;
	
	
	@Test(priority = 1)
	void openningWebTable() {
		
		HomePage hp=new HomePage(driver);//taking much time as site is slow
		hp.click_tagElements();
		table=new WebTableClass(driver);
		table.clickWebTableOption();
		
	}
	
	@Test(priority = 2, dataProvider = "mydata",dataProviderClass = ExcelDataProvider.class)
	void fillingTableForm(String firstname,String lastname,String age,String email,String salary,String departmant) {
		//System.out.println(firstname);

		table.clickBtnAll();
		table.enterFirstName(firstname);
		table.enterLastName(lastname);
		table.enterUserEmail(email);
		table.enterAge(age);
		table.enterSalary(salary);
		table.enterDepartment(departmant);
		table.clickSubmit();
	}
	
	@Test(priority=3, dataProvider = "mydata",dataProviderClass = ExcelDataProvider.class)
	void validatingAndDeleting(String firstname,String lastname,String age,String email,String salary,String departmant) {
		
		Assert.assertEquals(true, table.getAtualFirstName(firstname));
	}
	
}