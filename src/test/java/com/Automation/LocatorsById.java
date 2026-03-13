package com.Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LocatorsById {

    public static void main(String[] args) {
        WebDriver driver = new EdgeDriver();
        
        driver.get("https://www.amazon.in/");
        driver.manage().window().maximize();
        
        // Explicit wait for the logo to be visible
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        boolean temp = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("nav-logo-sprites"))
        ).isDisplayed();
        
        if(temp) {
            System.out.println("Test Passed");
        } else {
            System.out.println("Test Failed");
        }
        
        driver.quit();
    }
}
