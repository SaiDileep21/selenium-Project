package com.popup;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChildWindowPopup {
	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		ChromeDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to the application
		driver.get("https://demoapps.qspiders.com/ui/browser?sublist=0");
		//get parent window id
		String parent=driver.getWindowHandle();
		//click on the view more button
		driver.findElement(By.xpath("//h2[text()='Watches']/../..//button[text()='view more']")).click();
		//get all window ids
		Set<String>allWindows=driver.getWindowHandles();
		for(String window:allWindows) {
			if(!window.equals(parent)) {
				driver.switchTo().window(window);
				break;
			}
		}
		//click on addtoCart button
		driver.findElement(By.xpath("//button[text()='Add to Cart']")).click();
		
		Thread.sleep(2000);
		//close the child window
		driver.close();
			

		
	}

}
