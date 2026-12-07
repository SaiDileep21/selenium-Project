package com.popup;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileDownloadPopup {
	public static void main(String[] args) throws InterruptedException {
		//launching the browser
		ChromeDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitlty wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to the appplication
		driver.get("https://demoapps.qspiders.com/ui/download?sublist=0");
		
		// locate this textfield and enter the text
		driver.findElement(By.id("writeArea")).sendKeys("saidileep");
		
		//locate the download button and click
		driver.findElement(By.id("downloadButton")).click();
		
		Thread.sleep(5000);
		
		//verify
		String path="C:\\Users\\saidi\\Downloads\\mytextfile.txt";
		File file=new File(path);
		if(file.exists()) {
			System.out.println("download successfully");
		}
		else {
			System.out.println("not downloaded ");
		}
		
		
	}

}
