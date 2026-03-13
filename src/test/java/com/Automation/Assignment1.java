package com.Automation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Assignment1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new EdgeDriver();
		
		driver.get("https://demo.nopcommerce.com/");
		
		String Expected_Title=driver.getTitle();
		
		if (Expected_Title.equals("nopCommerce demo store. Home page title")){
			System.out.println("Test Passed");
		}
		else {
			System.out.println("Test Failed");
		}
		
		driver.close();
		
		
		

	}

}
