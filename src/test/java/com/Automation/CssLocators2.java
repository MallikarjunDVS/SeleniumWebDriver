package com.Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class CssLocators2 {

	public static void main(String[] args) {
		
		WebDriver driver=new EdgeDriver();
		
		driver.get("https://www.geeksforgeeks.org/");
		driver.manage().window().maximize();
		
		//2. Tag and class combination. Syntax: Tag.Class
		driver.findElement(By.cssSelector("input.HomePageSearchContainer_homePageSearchContainer_container_input__1LS0r")).sendKeys("JavaScript");

	}

}
