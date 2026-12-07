package com.handling_multiple_elements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandilingMultipleElements {
	public static void main(String[] args) throws InterruptedException {
		// launch the browser 
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		
		// maximise the window
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		// navigate to the application
		driver.get("https://demoapps.qspiders.com/ui/link?sublist=0");
		Thread.sleep(2000);
		
		//locae all the links present on the webpage
		List<WebElement> element=driver.findElements(By.tagName("a"));
		
		// iterate each element out of the link
		for(WebElement elements: element) {
			System.out.println(elements.getText());
		}
		
		//quit The Borwser
		driver.quit();
		
		
		
		
	}

}
