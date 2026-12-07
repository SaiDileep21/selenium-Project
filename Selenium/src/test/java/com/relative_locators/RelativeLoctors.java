package com.relative_locators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class RelativeLoctors {
	public static void main(String[] args) {
		//launching the browser 
		ChromeDriver driver=new ChromeDriver();
		//maximize the window 
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to application
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		//performing above()
		WebElement email=driver.findElement(By.id("email"));
		WebElement un=driver.findElement(RelativeLocator.with(By.tagName("input")).above(email));
		un.sendKeys("saidileep");
		
		//performing below()
		WebElement un1=driver.findElement(By.id("name"));
		WebElement email1=driver.findElement(RelativeLocator.with(By.tagName("input")).below(un1));
		email.sendKeys("saidileep9346@gmail.com");
		
//		//perfroming to leftOf
//		WebElement register=driver.findElement(By.xpath("//button[text()='Register']"));
//		WebElement loginLink=driver.findElement(RelativeLocator.with(By.tagName("a")).toLeftOf(register));
//		loginLink.click();
		
//		//perfroming toRightOf
//		WebElement login=driver.findElement(By.xpath("//a[text()=' Login Now']"));
//		WebElement reg=driver.findElement(RelativeLocator.with(By.tagName("button")).toRightOf(login));
//		reg.click();
		
		//performing near()
		WebElement register=driver.findElement(By.xpath("//button[text()='Register']"));
		WebElement pswd=driver.findElement(RelativeLocator.with(By.tagName("input")).near(register));
		pswd.sendKeys("saidileep@1223");
		
		
		
		
		
		
	}

}
