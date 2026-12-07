package com.handling_dropdowns;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelectDropdown {
	public static void main(String[] args) {
		// launching the browser
		ChromeDriver driver=new ChromeDriver();
		
		//maximising the window
		driver.manage().window().maximize();
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//navigate to the application
		driver.get("https://demoapps.qspiders.com/ui/dropdown/multiselect?sublit=1");
		
		//locating the dropdown
		WebElement dropdown=driver.findElement(By.id("select-multiple-native"));
		Select s=new Select(dropdown);
		s.selectByVisibleText("Mens Casual Premium ...");
		s.selectByValue("Mens Cotton Jacket");
		s.selectByIndex(4);
		
		//deselect the options
//		s.deselectByVisibleText("Mens Casual Premium ...");
//		s.deselectAll();
		
		// validation methods
		System.out.println(s.isMultiple());
		
		//getter methods 
		//getFirstSelectedOption
		WebElement first=s.getFirstSelectedOption();
//		System.out.println(first.getText());
		
		//GetAllSelectedOptions
//		List<WebElement> opt=s.getAllSelectedOptions();
//		for(WebElement option:opt) {
//			System.out.println(option.getText());
//		}
		
		//getOptions method
		List<WebElement> op=s.getOptions();
		for(WebElement options:op) {
			System.out.println(options.getText());
		} 
		
	}

}
