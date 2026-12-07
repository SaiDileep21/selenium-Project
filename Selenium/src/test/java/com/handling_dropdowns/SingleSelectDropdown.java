package com.handling_dropdowns;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SingleSelectDropdown {
	public static void main(String[] args) {
		// launching the browser 
		ChromeDriver driver=new ChromeDriver();
		
		// maximising the window
		driver.manage().window().maximize();
		
		// implicitly wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//navigate to the application
		driver.get("https://demoapps.qspiders.com/ui/dropdown?sublist=0");
		
		//handling single Select dropdown
//		
//		// selectByVisibleText
//		WebElement country=driver.findElement(By.id("select3"));
//		Select sel1=new Select(country);
//		sel1.selectByVisibleText("India");
//		
//		//selectByValue
//		WebElement state=driver.findElement(By.id("select5"));
//		Select sel2=new Select(state);
//		sel2.selectByValue("Mizoram");
//		
//		//selectByIndex index starts from 0
//		WebElement city=driver.findElement(By.xpath("//label[text()=\"City\"]/..//select"));
//		Select sel3=new Select(city);
//		sel3.selectByIndex(4);
//		
//		//deselect method
////		sel3.deselectByIndex(4);
//		
//		//validation methods
//		System.out.println(sel3.isMultiple());
//		
//		//getter methods
//		List<WebElement>options=sel3.getOptions();
//		for(WebElement option:options) {
//			System.out.println(option.getText());
//		}
//		
		
	
		
		
		
		
		
		
		
	}

}
