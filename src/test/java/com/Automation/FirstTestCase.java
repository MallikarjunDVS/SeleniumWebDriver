package com.Automation;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.WebDriver;

public class FirstTestCase {

	public static void main(String[] args) {
		
		//1.Launch Browser
		WebDriver driver=new EdgeDriver();
		
		//2.Open URL
		driver.get("https://www.flipkart.com/");
		System.out.println(driver.getTitle());
		
		//3.Validate title
		String actual_title=driver.getTitle();
		if (actual_title.equals("Online Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!")){
			System.out.println("Test Case Passed");
		}else {
			System.out.println("Test case Failed");
		}
		
		//4.Close Browser
		driver.quit();

	}

}
