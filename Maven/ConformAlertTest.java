package com.tka;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.edge.EdgeDriver;

public class ConformAlertTest {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();

		driver.get("https://practice-automation.com/popups/");
		driver.findElement(By.id("confirm")).click();
		Alert al = driver.switchTo().alert();
		Thread.sleep(1000);
		al.accept();
		// al.dismiss();
		String text = driver.findElement(By.id("confirm")).toString();
		if (text.contains("ok")) {
			System.out.println("Presead ok");
		} else if (text.contains("cancel")) {
			System.out.println("Presead cancel");

		}
	}

}
