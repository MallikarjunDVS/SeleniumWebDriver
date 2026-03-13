package com.Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class PartialLinkTest {

	public static void main(String[] args) {
		
		WebDriver driver=new EdgeDriver();
		
		driver.get("https://www.geeksforgeeks.org/");
		
		driver.findElement(By.partialLinkText("DS")).click();
		
		//Here we can provide partial LinkText.
		
		

	}

}
