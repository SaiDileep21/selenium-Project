package com.take_screenshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class WebPageScreenshot {
	public static void main(String[] args) throws IOException, InterruptedException {
		// launching the browser
		ChromeDriver driver=new ChromeDriver();
		// maximizing the window
		driver.manage().window().maximize();
		// implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to the application
		driver.get("https://demoapps.qspiders.com/ui?scenerio=1");
		Thread.sleep(3000);
		
		//take the screen shot
		File src=driver.getScreenshotAs(OutputType.FILE);
		File dest=new File("./Screenshots/demoapps.png");
		FileHandler.copy(src,dest);
		
		
		
	}

}
