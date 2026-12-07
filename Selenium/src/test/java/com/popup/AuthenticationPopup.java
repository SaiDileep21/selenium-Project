package com.popup;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;

public class AuthenticationPopup {
	public static void main(String[] args) {
		// launching the browser
		ChromeDriver driver=new ChromeDriver();
		// maximizing the window
		driver.manage().window().maximize();
		// implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to the application
		driver.get("https://basic-auth-git-shashis-projects-4fa03ca5.vercel.app/");
		
		
	}

}
