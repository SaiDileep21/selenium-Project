package com.github;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {
	public static void main(String[] args) {
		//launching the browser
		ChromeDriver driver =new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitlyWait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//navigate to the application
		driver.get("https://www.amazon.in");
		// Learning Git Pull
	}

}
