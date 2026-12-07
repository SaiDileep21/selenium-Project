package com.popup;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class HiddenDivisionPopup {
	public static void main(String[] args) {
		//launch the browser
		ChromeDriver driver=new ChromeDriver();
		//maximizing the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to the application
		driver.get("https://demoapps.qspiders.com/ui/hidden?sublist=0");
		//locate the add customer button
		driver.findElement(By.xpath("//button[text()='Add Customer']")).click();
		
		//locating the customer name
		driver.findElement(By.id("customerName")).sendKeys("saidileep");
		
		//locating email
		driver.findElement(By.id("customerEmail")).sendKeys("saidileep@gmail.com");
		
		
		
	}

}
