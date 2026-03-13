package com.Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class XpathDemo {

	public static void main(String[] args) {
		
		WebDriver driver=new EdgeDriver();
		
		driver.get("https://www.geeksforgeeks.org/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@class='HomePageSearchContainer_homePageSearchContainer_container_input__1LS0r']")).sendKeys("Java");
		

	}

}
