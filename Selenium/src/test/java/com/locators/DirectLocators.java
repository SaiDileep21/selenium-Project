package com.locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DirectLocators {
	public static void main(String[] args) throws InterruptedException {
		// launching the borwser
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		
		//maximising the window
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		// navigate to an application
		driver.get("https://www.shoppersstack.com/");
		Thread.sleep(2000);
		
		// locate login button by using id()
//		WebElement btn=driver.findElement(By.id("loginBtn"));
//		btn.click();
//		Thread.sleep(2000);
		
		// locate button by using name();
//		driver.findElement(By.name("loginBtn")).click();
//		
//		Thread.sleep(2000);
		
		// locate login button by using className()
//		 WebElement btn=driver.findElement(By.className("navbar_Loginbutton__O9-64"));
//				 btn.click();
//		 
//		Thread.sleep(2000);
		
//		//locate forgetpassword link by using link text
//		 WebElement forget=driver.findElement(By.linkText("Forgot Password?"));
//		 forget.click();
//		 
//		 Thread.sleep(2000);
		 
		 // loacte forgetPassword Link By using partialLinkText
//		 WebElement forget1=driver.findElement(By.partialLinkText("Forgot"));
//		 forget1.click();
//		 Thread.sleep(2000);
//		 
//		 driver.findElement(By.tagName("button")).click();
//		 Thread.sleep(2000);
		 
		// finding multiple elements by using tagname
		List<WebElement> button=driver.findElements(By.tagName("button"));
		for(WebElement list:button){
			System.out.println("Text: [" + list.getText() + "]");
		}
		Thread.sleep(2000);
		 
		
		// closing the browser
		driver.quit();
		
	}

}
