
package com.handling_dropdowns;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.StaleElementReferenceException;

public class CustomDropdowns {

    public static void main(String[] args) throws InterruptedException {

        // launch the browser
        ChromeDriver driver = new ChromeDriver();

        // maximize the window
        driver.manage().window().maximize();

        // implicitly wait
        driver.manage().timeouts().implicitlyWait(
            Duration.ofSeconds(10));

        // navigate to the application
        driver.get("https://www.amazon.in/");

        // locate and enter text in search textfield
        WebElement search = driver.findElement(
            By.id("twotabsearchtextbox"));

        search.sendKeys("iphone");

        // list all suggestions
        By locator = By.xpath(
            "//div[@class='left-pane-results-container']//div");

        // loop through suggestions
        try {

            List<WebElement> sugg = driver.findElements(locator);

            for (WebElement suggestions : sugg) {

                String allsugg = suggestions.getText();

                System.out.println(allsugg);

                if (allsugg.contains("iphone 18 pro")) {

                    // locate element again
                    WebElement element = driver.findElement(
                        By.xpath("//div[@class='left-pane-results-container']//div[contains(.,'iphone 18 pro')]"));

                    element.click();

                    break;
                }
            }

        } catch (StaleElementReferenceException e) {

            System.out.println("Element became stale. Locate again.");

        }

        driver.quit();
    }
}


