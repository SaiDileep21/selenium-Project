package com.popup;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertPopUp {
	public static void main(String[] args) throws InterruptedException {
		//launching the browser
		ChromeDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to the application
		driver.get("https://testautomationpractice.blogspot.com/");
		//locate the simple alert popup
		driver.findElement(By.id("alertBtn")).click();
		
		Thread.sleep(2000);
		
		//handle the popup
		driver.switchTo().alert().accept();
		
		
	}

}
