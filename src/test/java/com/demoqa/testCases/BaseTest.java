package com.demoqa.testCases;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxBinary;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.beust.jcommander.Parameter;

public class BaseTest {

	public static WebDriver driver;//static because under onTestFailier new friver object will not create
	String remoteURL="http://localhost:4444/";
	
	@Parameters({"browser","execution"})
	@BeforeClass
	void setup(@Optional("firefox") String browser,@Optional("local") String execution) {
		try {
			if(execution.equalsIgnoreCase("local"))
				switch(browser.toLowerCase()) {
					case"chrome":driver=new ChromeDriver();break;
					case"edge":System.setProperty("webdriver.edge.driver", "D:\\manish work space\\msedgedriver.exe");
								driver=new EdgeDriver();break;
					case"firefox":driver=new FirefoxDriver();break;
					default:System.out.println("switch to browser not working in baseTest");
					}
			else if(execution.equalsIgnoreCase("docker"))
				switch(browser.toLowerCase()) {
					case "chrome":driver=new RemoteWebDriver(new URL(remoteURL),new ChromeOptions());break;
					case "edge":driver=new RemoteWebDriver(new URL(remoteURL),new EdgeOptions());break;
					case "firefox":driver=new RemoteWebDriver(new URL(remoteURL),new FirefoxOptions());break;
					default:System.out.println("switching for remote execution for browser not valid");
					}	
		}
		catch (MalformedURLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
				
		
		driver.get("https://demoqa.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	
	@AfterClass
	void tearDown() throws InterruptedException {
		Thread.sleep(5000);
		driver.quit();
		
	}
	
	public String rendomString(int size) {
		return RandomStringUtils.randomAlphabetic(size);
	}
	public String getScreenshot(String tName) throws IOException {
		String timeStamp=new SimpleDateFormat("dd.MM.yyyy.hh.mm").format(new Date());
		
		File sourcefile=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\"+tName+"-"+timeStamp+".png";
		File targetFile=new File(targetFilePath);
		//sourcefile.renameTo(targetFile);
		FileUtils.copyFile(sourcefile, targetFile);
		
		return targetFilePath;//returning path of this file which we will use in onTestFailer method to add in report
	}
	
	 
	
	
}




