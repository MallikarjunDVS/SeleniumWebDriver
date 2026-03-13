package com.Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class CssLocators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new EdgeDriver();
		
		driver.get("https://www.tpointtech.com/");
		driver.manage().window().maximize();
		
		//1. Tag and Id Combination. Syntax: Tag#Id
		driver.findElement(By.cssSelector("input#searchInput")).sendKeys("Java");
		//driver.findElement(By.cssSelector("#searchInput")).sendKeys("Java"); Tag is optional
		

		
		

	}

}
