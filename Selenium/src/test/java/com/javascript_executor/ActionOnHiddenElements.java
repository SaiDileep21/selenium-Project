package com.javascript_executor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ActionOnHiddenElements {
	public static void main(String[] args) {
		//launching the browser
		ChromeDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to the application
		driver.get("https://www.facebook.com/reg/?entry-point=login&next=");
		
		//locating the hidden element 
		WebElement input=driver.findElement(By.id("_r_q_"));
		driver.executeScript("arguments[0].value='milan'",input);
		
		
	} 

}
