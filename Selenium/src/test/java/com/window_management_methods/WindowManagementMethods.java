package com.window_management_methods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowManagementMethods {
	public static void main(String[] args) throws InterruptedException {
		// launching the browser
		ChromeDriver driver=new ChromeDriver();
		
		// maximising the window
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		// minimizing the window
		driver.manage().window().minimize();
		Thread.sleep(2000);
		
		//make the window full Screen
		driver.manage().window().fullscreen();
		Thread.sleep(2000);
		
		// get the size of the window
		 Dimension size=driver.manage().window().getSize();
		System.out.println(size);
		
		// set the size of the window 
		driver.manage().window().setSize(new Dimension(800,600));
		
		// get the position of the window 
		Point position =driver.manage().window().getPosition();
		System.out.println(position);
		
		// set the position of the window 
		driver.manage().window().setPosition(new Point( 8, 9));
		Thread.sleep(2000);
		
		// quit the browser
		driver.quit();
		
		
		
		
		
		
	}

}
