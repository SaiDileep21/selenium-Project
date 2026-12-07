package com.handling_mouse_and_keyboard_actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ContextClick {
	public static void main(String[] args) {
		//launch the browser
		ChromeDriver driver=new ChromeDriver();
		
		// maximize the window
		driver.manage().window().maximize();
		    
		// implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//navigate to the application
		driver.get("https://demoapps.qspiders.com/ui/button/buttonRight?sublist=1");
		
		//locate the rightclick button
		WebElement rightClick=driver.findElement(By.id("btn_a"));
		
		// perform contextClick
		Actions action=new Actions(driver);
//		action.moveToElement(rightClick).contextClick().perform();
		//perfrom contextClick(WebElement);
		action.contextClick(rightClick).perform();
		
	}

}
