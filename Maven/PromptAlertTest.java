package com.tka;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class PromptAlertTest {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://practice-automation.com/popups/");
		driver.findElement(By.id("prompt")).click();
		Alert al = driver.switchTo().alert();
		al.sendKeys("Kiran acadmey");
		al.accept();
		String text = driver.findElement(By.id("prompt")).toString();
		
		if (  text.contains("Nice")) {
			System.out.println("Presead ok");
		}else if(  text.contains("Fine")) {
			System.out.println("Presead cancel");
			
		}
}
}
