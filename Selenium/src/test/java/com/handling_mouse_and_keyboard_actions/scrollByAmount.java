package com.handling_mouse_and_keyboard_actions;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class scrollByAmount {
	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		ChromeDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to the application
		driver.get("https://doodles.google");
		
		//scroll vertically
		Actions action=new Actions(driver);
//		action.scrollByAmount(0, 1000).perform();
//		Thread.sleep(2000);
		//scroll upwards
//		action.scrollByAmount(0, -500).perform();	
		//scroll vertically
//		action.scrollByAmount(500,0).perform();
	}

}
