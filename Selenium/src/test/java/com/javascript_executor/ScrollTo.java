package com.javascript_executor;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollTo {
	public static void main(String[] args) throws InterruptedException {
		//launching the Browser
		ChromeDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to the aplication
		driver.get("https://doodles.google/");
		//scroll the webpage vertically down
		driver.executeScript("window.scrollTo(0,1000)");
		
		Thread.sleep(2000);
		
		driver.executeScript("window.scrollBy(0,-500)");
		
		
	}

}
