package com.navigate_methods;

import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateMethods {
	public static void main(String[] args) throws InterruptedException {
		// Launching the browser
		ChromeDriver driver=new ChromeDriver();
		
		// maximise the window
		driver.manage().window().maximize();
		
		//navigate to an application
		driver.navigate().to("https://www.flipkart.com");
		
		Thread.sleep(2000);
		
		// to navigate to the previous page 
		driver.navigate().back();
		Thread.sleep(2000);
		
		// to navigate to the forward page
		driver.navigate().forward();
		Thread.sleep(2000);
		
		// to refresh the web page
		driver.navigate().refresh();
		Thread.sleep(2000);
		
		
		
		driver.quit();
		
		
	}

}
