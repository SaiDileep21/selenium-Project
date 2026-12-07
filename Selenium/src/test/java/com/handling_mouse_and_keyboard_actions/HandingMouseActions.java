package com.handling_mouse_and_keyboard_actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandingMouseActions {
	public static void main(String[] args) {
		//launching the browser
		ChromeDriver driver=new ChromeDriver();
		
		//maximising the window
		driver.manage().window().maximize();
		
		// implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		// navigate to an application
		driver.get("https://demoapps.qspiders.com/ui/mouseHover?sublist=1");
		
		// locate the information icon
		WebElement icon=driver.findElement(By.xpath("//img[@src=\"/assets/message-hint-nbRmWGWf.png\"]"));
		
		//perform action mouseHover
		Actions actions=new Actions(driver);
		actions.moveToElement(icon).perform();
		
		
	}

}
