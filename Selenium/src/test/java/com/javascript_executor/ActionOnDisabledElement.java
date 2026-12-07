package com.javascript_executor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ActionOnDisabledElement {
	public static void main(String[] args) {
		//launching the browser
		ChromeDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to the application
//		driver.get("https://www.oracle.com/java/technologies/javase-jdk26-doc-downloads.html");
//		
//		// locate the download button and click
//		driver.findElement(By.xpath("//a[text()='jdk-26.0.2_doc-all.zip']")).click();
//		
//		// locate the disabled element and click
//		WebElement disabled=driver.findElement(By.xpath("//a[text()='Download jdk-26.0.2_doc-all.zip']"));
//		driver.executeScript("arguments[0].click()",disabled);
		
		driver.get("https://www.selenium.dev/selenium/web/web-form.html?utm_source=chatgpt.com");
		
		// loacte the disabled element 
		WebElement disableTextfield=driver.findElement(By.xpath("//input[@name=\"my-disabled\"]"));
		driver.executeScript("arguments[0].value='hello'",disableTextfield);
		
		
	}

}
