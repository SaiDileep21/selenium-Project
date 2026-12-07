package com.popup;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadPopup {
	public static void main(String[] args) {
		// launch the browser
		ChromeDriver driver=new ChromeDriver();
		// maximize the window
		driver.manage().window().maximize();
		// implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// navigate to the application
		driver.get("https://blueimp.github.io/jQuery-File-Upload/");
		
		String file="C:\\Users\\saidi\\OneDrive\\Pictures\\fitness.jpg";
		
		System.out.println(new java.io.File(file).exists());
		//locate the webelement which the file upload path
		driver.findElement(By.name("files[]")).sendKeys(file);
		
		
		
	}

}
