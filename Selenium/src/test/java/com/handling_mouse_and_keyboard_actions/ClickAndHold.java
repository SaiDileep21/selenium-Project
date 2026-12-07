package com.handling_mouse_and_keyboard_actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ClickAndHold {
	public static void main(String[] args) throws InterruptedException {
		// launching the browser
		ChromeDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//navigate to the application
		driver.get("https://demoapps.qspiders.com/ui/clickHold?sublist=0");
		
		//locate the circle image 
//		WebElement circle=driver.findElement(By.id("circle"));
//		Actions action=new Actions(driver);
//		action.moveToElement(circle).clickAndHold().perform();
		
		//clickAndHold (Webelement target)
		WebElement circle=driver.findElement(By.id("circle"));
		Actions action=new Actions(driver);
		action.clickAndHold(circle).perform();
		
		Thread.sleep(2000);
		
		//release()
		action.moveToElement(circle).release().perform();
//		action.release().perform();
	}

}
