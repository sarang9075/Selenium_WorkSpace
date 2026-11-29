package com.jbk;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class RegisterPage {

	WebDriver driver = new EdgeDriver();

	public void positiveScenario() throws InterruptedException {

		driver.get("https://www.tutorialspoint.com/selenium/practice/register.php");
		driver.manage().window().maximize();

		System.out.println("-----Positive Scenario-----");

		driver.findElement(By.id("firstname")).sendKeys("Sarang");
		driver.findElement(By.id("lastname")).sendKeys("Gote");
		driver.findElement(By.id("username")).sendKeys("Sarang123");
		driver.findElement(By.id("password")).sendKeys("Sarang@123");

		driver.findElement(By.xpath("//input[@value='Register']")).click();

		Thread.sleep(1000);
		System.out.println("Positive Scenario Executed");
	}

	public void invalidScenario() throws InterruptedException {

		driver.get("https://www.tutorialspoint.com/selenium/practice/register.php");

		System.out.println("-----Negative Scenario-----");

		driver.findElement(By.id("firstname")).sendKeys("Sarang");
		driver.findElement(By.id("lastname")).sendKeys("Gote");
		driver.findElement(By.id("username")).sendKeys("Sarang123");
		driver.findElement(By.id("password")).sendKeys("");

		driver.findElement(By.xpath("//input[@value='Register']")).click();

		Thread.sleep(1000);
		System.out.println("Negative Scenario Executed");
	}

	public void closeBrowser() {
		driver.quit();
	}
}