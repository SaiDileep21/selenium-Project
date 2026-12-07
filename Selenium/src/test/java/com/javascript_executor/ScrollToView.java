package com.javascript_executor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollToView {
	public static void main(String[] args) {
		//launch the browser
		ChromeDriver driver =new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to the application
		driver.get("https://doodles.google/");
		
		// locate the web element till we want to scroll
		WebElement doodle=driver.findElement(By.xpath("//h2[text()='Find your Doodle']"));
		
		
		//scroll the webpage until element comes to the top of the view port
		driver.executeScript("arguments[0].scrollIntoView(true)",doodle);
		
		//scroll the webpage until element comes to the top of the view port
		driver.executeScript("arguments[0].scrollIntoView(false)",doodle);
		
	}

}
