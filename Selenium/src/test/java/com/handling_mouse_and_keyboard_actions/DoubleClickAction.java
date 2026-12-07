package com.handling_mouse_and_keyboard_actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClickAction {
	public static void main(String[] args) {
		// launching the browser
		ChromeDriver driver=new ChromeDriver();
		// maximizing the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//navigate to the application
		driver.get("https://demoapps.qspiders.com/ui/button/buttonDouble?sublist=2");
		
		//locate yes button
		WebElement yes=driver.findElement(By.id("btn_a"));
		
		//perform double click action
		Actions act=new Actions(driver);
		act.moveToElement(yes).doubleClick().perform();
		
		//perform doubleClick(WebElement)
		act.doubleClick(yes).perform();
		
	}

}
