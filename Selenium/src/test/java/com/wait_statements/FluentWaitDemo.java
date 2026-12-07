package com.wait_statements;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class FluentWaitDemo {
	public static void main(String[] args) {
		// launching the browser
		ChromeDriver driver=new ChromeDriver();
		
		// maximising the window
		driver.manage().window().maximize();
		
		// implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		// navigate to the filpkart application
		driver.get("https://www.shoppersstack.com/products_page/82");
		
		// identify the pincode textfield and enter a valid pincode
		WebElement check=driver.findElement(By.id("Check Delivery"));
		check.sendKeys("500060");
		
		// fluent Wait
		WebElement check1=driver.findElement(By.id("Check"));
		FluentWait wait =new FluentWait(driver);
		wait.withTimeout(Duration.ofSeconds(10));
		wait.pollingEvery(Duration.ofSeconds(2));
		wait.ignoring(NoSuchElementException.class);
		wait.until(ExpectedConditions.elementToBeClickable(check1));
		check1.click();
		
	}

}
