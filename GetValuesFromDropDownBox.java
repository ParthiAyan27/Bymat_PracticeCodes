package com.practice.select.dropdownfunctionality;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class GetValuesFromDropDownBox {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		WebDriver driver;

		// TODO Auto-generated method stub

		String Browser = "Chrome";

		if (Browser.equalsIgnoreCase("Chrome")) {

			driver = new ChromeDriver();// this object is responsible to launch the browser

			System.out.println("Chrome browser is launched successfully");

			driver.manage().window().maximize();
		}

		else if (Browser.equalsIgnoreCase("Edge")) {
			driver = new EdgeDriver();
			driver.manage().window().maximize();

			System.out.println("Edge browser is launched successfully");

		} else {

			driver = new FirefoxDriver();
			driver.manage().window().maximize();

			Thread.sleep(3000);
			System.out.println("Firefox browser is launched successfully");
		}

		driver.get("https://demo.automationtesting.in/Register.html");
		Thread.sleep(3000);
		
		

	}

}
