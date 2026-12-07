package com.handling_mouse_and_keyboard_actions;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollByAmount1 {
	public static void main(String[] args) {
		//launch the browser
		ChromeDriver driver=new ChromeDriver();
		//maiximize the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//navigate to the appliaction
		driver.get("https://doodleforgoogle.doodles.google/");
		Actions act=new Actions(driver);
		act.scrollByAmount(0, 1000).perform();
		
	}
}
