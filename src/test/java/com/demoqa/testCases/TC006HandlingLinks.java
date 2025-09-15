package com.demoqa.testCases;

import java.io.IOException;

import org.testng.annotations.Test;

import com.demoqa.pageObject.HomePage;
import com.demoqa.pageObject.LinksPageClass;

public class TC006HandlingLinks extends BaseTest{

	@Test
	void verifingStatusCodeOfLinks() throws IOException {
		
		HomePage hp=new HomePage(driver);
		hp.click_tagElements();
		
		LinksPageClass lp=new LinksPageClass(driver);
		lp.clickLinksOption();
		lp.linkTesting();
		getScreenshot(this.getClass().getName());
		
	}
}
