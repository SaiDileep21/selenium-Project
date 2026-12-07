package com.webelement_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementMethods {
	public static void main(String[] args) throws InterruptedException {
		// launching the borwser 
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		
		// maximise the window 
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		//navigate to an application
		driver.get("https://www.shoppersstack.com");
		Thread.sleep(7000);
		
		//click on Login Button
//		driver.findElement(By.id("loginBtn")).click();
//		Thread.sleep(2000);
		
//		// getSize()
//		WebElement element=driver.findElement(By.id("loginBtn"));
//		System.out.println(element.getSize());
		
		//getLocation
//		WebElement element=driver.findElement(By.id("loginBtn"));
//		System.out.println(element.getLocation());
		
//		//getRect
//		WebElement element1=driver.findElement(By.id("loginBtn"));
//		System.out.println(element1.getRect().getHeight());
//		System.out.println(element1.getRect().getWidth());
//		System.out.println(element1.getRect().getX());
//		System.out.println(element1.getRect().getY());
		
//		//getAttribute
		WebElement element=driver.findElement(By.id("email"));
		System.out.println(element.getAttribute("id"));
//		
//		// getDom Attribute
//		WebElement element1=driver.findElement(By.id("email"));
//		System.out.println(element1.getDomAttribute("value"));
//		
//		//getDomProperty()
//		WebElement element2=driver.findElement(By.id("email"));
//		System.out.println(element2.getDomProperty("value"));
//		
//		
//		
		// quit the browser
		driver.quit();
		
		
		
	}

}
