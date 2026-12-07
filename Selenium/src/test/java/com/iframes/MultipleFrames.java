package com.iframes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleFrames {
	public static void main(String[] args) {
		// launching the browser
		ChromeDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to the application
		driver.get("https://ui.vision/demo/Webtest/frames/");
		
		//locate the frame2
		WebElement frame2=driver.findElement(By.xpath("//frame[@src=\"frame_2.html\"]"));
		
		//shift the driver control to the frame 2
		driver.switchTo().frame(frame2);
		
		//locate the textfield
		driver.findElement(By.name("mytext2")).sendKeys("hello");
		
		//shift driver control back to the main webpage
		driver.switchTo().defaultContent();
		
		//locate the frame 3
		WebElement frame3=driver.findElement(By.xpath("//frame[@src=\"frame_3.html\"]"));
		// shift the driver control to the frame 3
		driver.switchTo().frame(frame3);
		
		//locate the textfield in frame 3
		driver.findElement(By.name("mytext3")).sendKeys("hii");
		
		
		
		
		
	}

}
