package com.browser_action_methods;

import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserActionMethods {
	public static void main(String[] args) throws InterruptedException {
		// Launch the browser
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		
		// maximise the window 
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		// To navigate to an Application
		driver.get("https://www.flipkart.com");
		
		
		Thread.sleep(2000);
		
		//fetching the title of the webpage
		String title=driver.getTitle();
		System.out.println(title);
		
		String expTitle="flipkart";
		
		if(expTitle.equals(title)) {
			System.out.println("validation passed");
		}
		else{
			System.out.println("validation failed");
	
		}
		
		
		//fetching the current url of web application
		String url=driver.getCurrentUrl();
		System.out.println(url);
		
		//fetching the source code of the application
//		String source=driver.getPageSource();
//		System.out.println(source);
		
		// close the browser window 
//		driver.close();
		
		//close the browser by using quit method
		driver.quit();
		
	}
	

}
