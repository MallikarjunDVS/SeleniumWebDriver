package com.Automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class TagName2 {

	public static void main(String[] args) {
		
WebDriver driver=new EdgeDriver();
		
		driver.get("https://www.tpointtech.com/");
		driver.manage().window().maximize();
		
		List<WebElement> temp=driver.findElements(By.tagName("img"));
		System.out.println("Total number of Images in a Website: "+temp.size());
		
		//Checking how many total no. of Images are there in a Website.

	}

}
