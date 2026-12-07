package com.launching;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class LaunchingTheBrowsers {
	public static void main(String[] args) throws InterruptedException {
		// launch the chrome browser
		ChromeDriver driver=new ChromeDriver();
		
		
		driver.get("https://www.flipkart.com");
		
		
		// launching the edge Browser
//		EdgeDriver driver=new EdgeDriver();
		
		// launching the safari Browser
//		SafariDriver driver=new SafariDriver();
		
		// lunching the firefox browser
//		FirefoxDriver driver=new FirefoxDriver();
		
		
		
		
		
		
	}

}
