package com.wait_statements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait {
	public static void main(String[] args) {
		// launching the browser
		ChromeDriver driver=new ChromeDriver();
		
		// maximize the window
		driver.manage().window().maximize();
		
		// implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		// navigate to the application
		driver.get("https://www.shoppersstack.com/products_page/82");
		
		// locate pincode textfield 
		WebElement pin=driver.findElement(By.id("Check Delivery"));
		pin.sendKeys("500055");
		
		//locate the check button
		WebElement check=driver.findElement(By.id("Check"));
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(check));
		check.click();
		
		
	}

}
