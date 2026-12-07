package com.javascript_executor;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollBy {
	public static void main(String[] args) {
		//launch the browser 
		ChromeDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to the application
		driver.get("https://doodles.google/");
		
		//scroll the window by 500 pixels down
		driver.executeScript("window.scrollBy(0,500)");
		
		//scroll again from the current position to 200 pixel down
		driver.executeScript("window.scrollBy(0,200)");
		
	}

}