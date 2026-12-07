package com.handling_mouse_and_keyboard_actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollToElement {
	public static void main(String[] args) {
		//launch the browser
		ChromeDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//navigate to the application
		driver.get("https://www.amazon.in");
		//locate the element
		WebElement ele = driver.findElement(By.xpath("//div[text()='Get to Know Us']"));
		Actions act=new Actions(driver);
		act.scrollToElement(ele).perform();
	}

}
