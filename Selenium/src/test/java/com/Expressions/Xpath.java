package com.Expressions;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath {
	public static void main(String[] args) throws InterruptedException {
		// launching the browser 
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		
		// maximising the browser
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		//navigating to the application
		driver.get("https://www.shoppersstack.com");
		Thread.sleep(5000);
		
		//locate login button by using xpath by attribute
		driver.findElement(By.xpath("//button[@id='loginBtn']")).click();
		Thread.sleep(2000);
		
		//enter email in the email textfield 
		driver.findElement(By.xpath("//input[contains(@class,'MuiInputBase-input MuiOutlinedInput-input MuiInputBase-inputMar')]")).sendKeys("saidileep9346@gmail.com");
        Thread.sleep(2000);
        // enter password in the password textfield 
        driver.findElement(By.xpath("//input[@name=\"Password\"]")).sendKeys("Saidileep@123");
        Thread.sleep(2000);
        
        //click on login button by using xpath by text()
        driver.findElement(By.xpath("//span[text()='Login']")).click();
        Thread.sleep(2000);
        
        //search the product on the search textfield 
        driver.findElement(By.xpath("//input[@name=\"search\"]")).sendKeys("watch");
        Thread.sleep(2000);
        
        // click on search button
        driver.findElement(By.xpath(
        	    "//div[@class='navbar_searchContainer__ORhXB']//*[local-name()='svg']"
        	)).click();
        Thread.sleep(2000);
        
        
        //click on first watch 
        driver.findElement(By.xpath("//img[@alt=\"sonata wrist watch with blue dial\"]")).click();
        Thread.sleep(2000);
        
        //click on buy now button
        driver.findElement(By.xpath("//span[text()='buy now']")).click();
        Thread.sleep(2000);
        
        //click on add new address
        driver.findElement(By.xpath("//span[text()='Add New Address']")).click();
        Thread.sleep(2000);
        
        // name in the name textfield by xpath by multiple attributes
        driver.findElement(By.xpath("//input[@name=\"Name\" and @id=\"Name\"]")).sendKeys("saidileep");
        Thread.sleep(2000);
        
       //enter hno in hno textfield 
        driver.findElement(By.xpath("//input[@aria-invalid=\"false\" and @name=\"House/Office Info\"]")).sendKeys("Hno 67 vinayaknagar ");
        Thread.sleep(2000);
        
        //enter steet number
        driver.findElement(By.xpath("//input[@aria-invalid=\"false\" and @name=\"Street Info\"]")).sendKeys("Qutbullapur");
        Thread.sleep(2000);
         
        // enter the land mark
        driver.findElement(By.xpath("//input[@name=\"Landmark\"]")).sendKeys("hanuman temple");
        Thread.sleep(2000);
        
		
		//quit the browser
		driver.quit();
		
		
	}

}
