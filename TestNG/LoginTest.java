package com.tka;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginTest {

	WebDriver driver;

	@BeforeClass
	void Openbrowser() throws InterruptedException {

		driver = new EdgeDriver();

		driver.manage().window().maximize();

		driver.get("https://javabykiran.com/liveproject/index.html");

		Thread.sleep(2000);
	}

	@Test
	void ValidLogin() throws InterruptedException {

		System.out.println("Positive Scenario - Valid Login");

		WebElement username = driver.findElement(By.id("email"));
		username.sendKeys("kiran@gmail.com");

		WebElement pwd = driver.findElement(By.id("password"));
		pwd.sendKeys("123456");

		WebElement signinbutton = driver.findElement(By.xpath("//*[@id=\"form\"]/div[3]/div/button"));

		signinbutton.click();

		Thread.sleep(2000);
	}

	@Test
	void InvalidEmail() throws InterruptedException {

		System.out.println("Negative Scenario - Invalid Email");

		WebElement username1 = driver.findElement(By.id("email"));
		username1.sendKeys("kirangmail.com");

		WebElement pwd1 = driver.findElement(By.id("password"));
		pwd1.sendKeys("123456");

		WebElement signinbutton1 = driver.findElement(By.xpath("//*[@id=\"form\"]/div[3]/div/button"));

		signinbutton1.click();

		Thread.sleep(2000);
	}

	@AfterClass
	void Closebrowser() {

		driver.quit();
	}
}