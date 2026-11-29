package com.jbk;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Login_Page_Test {
	WebDriver driver = new EdgeDriver();

	public void positiveScenario() throws InterruptedException {
		driver.get("https://javabykiran.com/liveproject/index.html");
		driver.manage().window().maximize();

		System.out.println("-----Positive Scenario-----");
		driver.findElement(By.id("email")).sendKeys("kiran@gmail.com");
		driver.findElement(By.id("password")).sendKeys("123456");
		driver.findElement(By.xpath("//*[@id=\"form\"]/div[3]/div/button")).click();
		Thread.sleep(1000);

	}

	public void invalidEmailScenario() throws Exception {

		driver.get("https://javabykiran.com/liveproject/index.html");

		System.out.println("Negative Scenario - Invalid Email");

		driver.findElement(By.id("email")).sendKeys("kirangmail.com");
		driver.findElement(By.id("password")).sendKeys("123456");
		driver.findElement(By.xpath("//*[@id=\"form\"]/div[3]/div/button")).click();

		Thread.sleep(1000);
	}

	public void invalidPasswordScenario() throws Exception {

		driver.get("https://javabykiran.com/liveproject/index.html");

		System.out.println("Negative Scenario - Invalid Password");

		driver.findElement(By.id("email")).sendKeys("kiran@gmail.com");
		driver.findElement(By.id("password")).sendKeys("123");
		driver.findElement(By.xpath("//*[@id=\"form\"]/div[3]/div/button")).click();

		Thread.sleep(1000);
	}

	public void closeBrowser() {
		driver.quit();
	}
}
