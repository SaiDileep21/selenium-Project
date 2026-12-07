package com.popup;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConfirmationPopup {
	public static void main(String[] args) throws InterruptedException {
		// launching the browser
		ChromeDriver driver=new ChromeDriver();
		//maximise the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to the application
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//locate confirmation alert
		driver.findElement(By.id("confirmBtn")).click();
		
		Thread.sleep(2000);
		//handle Confirmation popup
		driver.switchTo().alert().dismiss();
		   
		
	}

}
