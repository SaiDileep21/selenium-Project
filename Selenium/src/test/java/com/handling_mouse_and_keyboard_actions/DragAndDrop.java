package com.handling_mouse_and_keyboard_actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {
	public static void main(String[] args) {
		// launch the browser
		ChromeDriver driver=new ChromeDriver();
		// maximize the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to the application
		driver.get("https://demoapps.qspiders.com/ui/dragDrop/dragToCorrect?sublist=2");
		// locate the source element
		WebElement source=driver.findElement(By.xpath("//div[text()='Mobile Charger']"));
		WebElement target=driver.findElement(By.xpath("//div[contains(@class,'drop-column  min-h-[200px] bg-slate-100')]"));
		Actions action=new Actions(driver);
		action.dragAndDrop(source, target).perform();
		
		
	}

}
