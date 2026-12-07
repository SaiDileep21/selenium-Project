package com.iframes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class SingleFrame {
	public static void main(String[] args) {
		//launch the browser
		ChromeDriver driver=new ChromeDriver();
		//maximize the window 
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to the application
		driver.get("https://ui.vision/demo/webtest/frames/");
		
//		// switch to frame 1
		driver.switchTo().frame(0);
		
		// locate the textfield
		driver.findElement(By.name("mytext1")).sendKeys("hello");
		
	}
}
