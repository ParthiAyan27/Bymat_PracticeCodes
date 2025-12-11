package com.practice.select.dropdownfunctionality;


import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertRediffPage {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");

		System.out.println("Rediffmail login page is opened successfully");
		driver.findElement(By.xpath("//button[text()='Log In']")).click();

		System.err.println("Clicked on Login button");// it print as err output stream

		System.out.println("==============================");

		System.out.println("Clicked on Login button");

		Alert alert = driver.switchTo().alert();// Alert interface object creation now we can handle the alert popup using alert object 	
		String txt = alert.getText();
		System.out.println("Alert message is : " + txt);

		Thread.sleep(2000);
		alert.accept();// to click on OK button
	}

}
