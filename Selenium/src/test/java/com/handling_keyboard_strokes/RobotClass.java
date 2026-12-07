package com.handling_keyboard_strokes;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RobotClass {
	 public static void main(String[] args) throws InterruptedException, AWTException {
		// launching the browser
		 ChromeDriver driver=new ChromeDriver();
		 //maximising the window
		 driver.manage().window().maximize();
		 //navigate to the application
		 driver.get("https://demoapps.qspiders.com/ui?scenerio=1");
		 Thread.sleep(2000);
		 
		 WebElement name =driver.findElement(By.id("name"));
		 name.sendKeys("saidileep");
		
		 //select the text in name textfield
		 Robot robot=new Robot();
		 //ctrl+A
		 robot.keyPress(KeyEvent.VK_CONTROL);
		 robot.keyPress(KeyEvent.VK_A);
		 robot.keyRelease(KeyEvent.VK_CONTROL);
		 robot.keyRelease(KeyEvent.VK_A);
		 
		 //ctrl+c
		 robot.keyPress(KeyEvent.VK_CONTROL);
		 robot.keyPress(KeyEvent.VK_C);
		 robot.keyRelease(KeyEvent.VK_CONTROL);
		 robot.keyRelease(KeyEvent.VK_C);
		 
		 //shift the TAB
		 robot.keyPress(KeyEvent.VK_TAB);
		 robot.keyRelease(KeyEvent.VK_TAB);
		 
		 //paste
		 robot.keyPress(KeyEvent.VK_CONTROL);
		 robot.keyPress(KeyEvent.VK_V);
		 robot.keyRelease(KeyEvent.VK_CONTROL);
		 robot.keyRelease(KeyEvent.VK_V);
		 
		 Thread.sleep(2000);
		 
		 //quit the browser
		 driver.quit();
		 
		 
		 
	}

}
