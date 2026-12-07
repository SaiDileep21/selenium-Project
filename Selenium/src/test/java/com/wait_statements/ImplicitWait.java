package com.wait_statements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitWait {
	public static void main(String[] args) {
		// launching the browser 
		ChromeDriver driver=new ChromeDriver();
		
		// maximizing the window
		driver.manage().window().maximize();
		
		// implicit wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//navigate to the application
		driver.get("https://demoapps.qspiders.com/ui?scenerio-1");
		
		WebElement name=driver.findElement(By.id("name"));
		name.sendKeys("saidileep");
		
		driver.quit();
		
	}

}
