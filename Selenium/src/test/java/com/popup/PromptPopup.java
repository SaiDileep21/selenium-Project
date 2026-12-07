package com.popup;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class PromptPopup {
	public static void main(String[] args) {
		// launching the browser
		ChromeDriver driver=new ChromeDriver();
		//maximise the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to the application
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//locate the prompt popup
		driver.findElement(By.id("promptBtn")).click();
		
		//switch the driver control
		Alert alert=driver.switchTo().alert();
		alert.sendKeys("saidileep");
		alert.accept();
		
		
		
	}
		

}
