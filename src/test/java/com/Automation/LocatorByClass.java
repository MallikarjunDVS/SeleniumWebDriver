package com.Automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class LocatorByClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new EdgeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.tpointtech.com/");
		
		List<WebElement>headerLinks=driver.findElements(By.className("nav-item"));
		System.out.println(headerLinks.size());

	}

}
// className -> We use this to Locate multiple we elements.
// It will return multiple WebElements, so we store it in a list.
//