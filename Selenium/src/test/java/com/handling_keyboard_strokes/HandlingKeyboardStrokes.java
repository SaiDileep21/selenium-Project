package com.handling_keyboard_strokes;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingKeyboardStrokes {
	public static void main(String[] args) throws InterruptedException {
		// launching the browser
		ChromeDriver driver=new ChromeDriver();
		
		// maximising the window
		driver.manage().window().maximize();
		
		//navigate to the application
		driver.get("https://demoapps.qspiders.com/ui?scenerio-1");
		Thread.sleep(2000);
		
		//performing keyboard actions
		WebElement element=driver.findElement(By.id("name"));
		element.sendKeys("saidileep",Keys.TAB,"saidileep9346@gmail.com",Keys.TAB,"12345667",Keys.ENTER);
		Thread.sleep(2000);
		
		//quit the browser
		driver.quit();
		
		
	}

}
