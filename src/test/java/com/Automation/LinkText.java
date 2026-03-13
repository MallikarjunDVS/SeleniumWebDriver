package com.Automation;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LinkText {
    public static void main(String[] args) {
        WebDriver driver = new EdgeDriver();
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//
//      
//        driver.get("https://www.amazon.in/");
//        driver.manage().window().maximize();
//        
//        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Home & Kitchen"))).click();
        
        driver.get("https://www.geeksforgeeks.org/");
        driver.findElement(By.linkText("DSA")).click();

    }
}