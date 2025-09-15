package com.demoqa.testCases;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Rough {

	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		WebElement ele = driver.findElement(By.xpath("//h5[text()='Elements']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", ele);
		//driver.findElement(By.xpath("//h5[text()='Elements']/parent::*/parent::*")).click();
//		WebElement ele = driver.findElement(By.xpath("//h5[text()='Elements']"));
//		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", ele);
//		ele.click();
		WebElement webTable=driver.findElement(By.xpath("//span[text()='Buttons']"));
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", webTable);
		driver.findElement(By.cssSelector("#tq3cL")).click();
		//driver.findElement(By.id("firstName")).sendKeys("manish");
		//((JavascriptExecutor)driver).executeScript("arguments[0].click()", opt);

	}

}
