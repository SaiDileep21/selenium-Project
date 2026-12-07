package com.window_handling_methods;

import java.util.Set;

import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandlingMethods {
	public static void main(String[] args) throws InterruptedException {
		// Launching the Browser 
		ChromeDriver driver=new ChromeDriver();
		
		Thread.sleep(2000);
		
		// maximizing the window
		driver.manage().window().maximize();
		
		// navigate to the application
		driver.get("https://www.flipkart.com");
		
		// fetch the current browser window id
	    String id=driver.getWindowHandle();
		System.out.println(id);
		
		driver.switchTo().newWindow(WindowType.TAB);
		
		
		driver.get("https://www.amazon.com");
		
		// fetch the all window ids
		 Set<String >id2=driver.getWindowHandles();
		System.out.println(id2);
		
		Thread.sleep(2000);
		
		
		// quit the browser
		driver.quit();
		
		
		
	}

}
