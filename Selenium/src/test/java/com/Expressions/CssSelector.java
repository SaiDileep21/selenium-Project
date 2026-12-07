package com.Expressions;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelector {
	public static void main(String[] args) throws InterruptedException {
		// launching the browser
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		
		//maximise the window
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		// navigate to an application
		driver.get("https://www.shoppersstack.com/");
		Thread.sleep(2000);
		
		//locate login button by using CssSelector
		driver.findElement(By.cssSelector("button[class='navbar_Loginbutton__O9-64']")).click();
		Thread.sleep(2000);
		
		// quit the browser
		driver.quit();
		
		
		
	}

}
