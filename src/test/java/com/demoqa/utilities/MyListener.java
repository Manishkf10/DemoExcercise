package com.demoqa.utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.apache.xmlbeans.impl.xb.xsdschema.impl.IncludeDocumentImpl;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.demoqa.pageObject.BasePage;
import com.demoqa.testCases.BaseTest;

public class MyListener implements ITestListener{

	public ExtentSparkReporter spark;//ui of report
	public ExtentReports extent;//populate common info
	public ExtentTest test;//creating test case entry in the report and update status of the test method
	 String myreport;
	
	 			//onstart start from xml then @Test
	public void onStart(ITestContext result) {		//ITestContex-->represent info of <test> from .xml file
		System.out.println("onStart");				//ITestResult-->represent info of @Test-block
														// ITestContext context = result.getTestContext(); now we access both info	
		
		String timeStamp=new SimpleDateFormat("dd.MM.yyyy.HH.mm").format(new Date());
	    myreport="Test-Report-"+timeStamp+".html";
	    
		
	    spark=new ExtentSparkReporter(".\\reports\\"+myreport); //location of reports
	    
	    spark.config().setDocumentTitle("Automation Reports");//name of report
	    spark.config().setReportName("Functional testing");//
	    spark.config().setTheme(Theme.STANDARD);//theme of report
	    
	    extent=new ExtentReports();//object initalizaton
	    extent.attachReporter(spark);//attached ExtentReports and ExtentSparkReporter
	    
	    extent.setSystemInfo("Tester Name", System.getProperty("user.name"));//this info will display in report
	    extent.setSystemInfo("Environment", "QA");
	    extent.setSystemInfo("Computer Name", "localhost");
	    
	    String browser=result.getCurrentXmlTest().getParameter("browser");//accessing this parameter from xml suite
	    String executionMode=result.getCurrentXmlTest().getParameter("execution");
	    extent.setSystemInfo("Browser Name", browser);
	    extent.setSystemInfo("Execution Mode", executionMode);
	    
	    List<String> includedGroups= result.getCurrentXmlTest().getExcludedGroups();
	    if(!includedGroups.isEmpty())
	    	extent.setSystemInfo("Groups", includedGroups.toString());
	    }
	
	
	
	public void onTestSuccess(ITestResult result) {
		System.out.println("onTestSuccess");
		test=extent.createTest(result.getTestClass().getName());//creating a new entry in report for this test and display @test class-name
		test.assignCategory(result.getMethod().getGroups());//display method specific group
		test.log(Status.PASS, result.getName()+" got successfully executed");//
		
	  }
	public void onTestFailure(ITestResult result) {
		System.out.println("onTestFailure");
		test=extent.createTest(result.getTestClass().getName());//creating a new entry in report for this test and display @test class-name
		test.assignCategory(result.getMethod().getGroups());//display method specific group
		test.log(Status.FAIL, result.getName()+" got failed");
		test.log(Status.INFO, result.getThrowable().getMessage());
		try {
			String imgpath=new BaseTest().getScreenshot(result.getName());
			test.addScreenCaptureFromPath(imgpath);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
	  }
	public void onTestSkipped(ITestResult result) {
		System.out.println("onTestSkipped");
		test=extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.SKIP, result.getName()+" got skipped");
		test.log(Status.INFO, result.getThrowable().getMessage());
	  }
	public void ontestStart(ITestResult result) {
		System.out.println("onStart");
		
		
	  }
	public void onFinish(ITestContext context) {
		System.out.println("onFinish");
		
		extent.flush();//generate the report
		
		//to open autometically report
		String pathOfExtentRepot=System.getProperty("user.dir")+"\\reports\\"+myreport;
		

		System.out.println(pathOfExtentRepot);
		File extentReport=new File(pathOfExtentRepot);
		
		try {
			Desktop.getDesktop().browse(extentReport.toURI());
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}
	
}
