package com.iframes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedIFrame {
	public static void main(String[] args) {
		// launch the browser
		ChromeDriver driver=new ChromeDriver();
		//maximize the window 
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//navigate to the application
		driver.get("https://ui.vision/demo/webtest/frames/");
		
		//locate the frame 3
		WebElement parentFrame=driver.findElement(By.xpath("//frame[@src=\"frame_3.html\"]"));
		
		//shift the curser to the frame 3
		driver.switchTo().frame(parentFrame);
		
		//locate child frame inside parent frame
		WebElement childFrame=driver.findElement(By.xpath("//iframe[@width=\"650\"]"));
		
		//shift the driver tothe child element
		driver.switchTo().frame(childFrame);
		
		driver.findElement(By.xpath("//div[@aria-label=\"I am a human\"]")).click();
	}
	

}
