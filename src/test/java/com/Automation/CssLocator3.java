package com.Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class CssLocator3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver=new EdgeDriver();
		
		driver.get("https://www.tpointtech.com/");
		driver.manage().window().maximize();
		
		//3. Tag and any other Attribute. Syntax: Tag[attribute="Value"]
		driver.findElement(By.cssSelector("input[placeholder='Search...'")).sendKeys("Java");
	
		

	}

}
