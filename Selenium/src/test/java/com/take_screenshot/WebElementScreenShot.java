package com.take_screenshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class WebElementScreenShot {
	public static void main(String[] args) throws IOException, InterruptedException {
		//launch the browser
		ChromeDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to the application
		driver.get("https://demoapps.qspiders.com/ui?scenerio=1");
		//locate the register button
		Thread.sleep(2000);
		
		WebElement register=driver.findElement(By.xpath("//button[text()='Register']"));
		File src=register.getScreenshotAs(OutputType.FILE);
		File dest=new File("./Screenshots/register.png");
		FileHandler.copy(src, dest);
	}

}
