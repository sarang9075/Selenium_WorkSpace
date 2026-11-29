
package com.tka;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class LoginTest {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new EdgeDriver();

		driver.manage().window().maximize();

		String url = "https://javabykiran.com/liveproject/index.html";

		// Positive Scenario

		driver.get(url);
		Thread.sleep(2000);

		System.out.println("-------Positive Scenario with valid Details--------------");

		WebElement username = driver.findElement(By.id("email"));
		username.sendKeys("kiran@gmail.com");

		WebElement pwd = driver.findElement(By.id("password"));
		pwd.sendKeys("123456");

		WebElement signinbutton = driver.findElement(By.xpath("//*[@id='form']/div[3]/div/button"));

		signinbutton.click();

		Thread.sleep(2000);

		// Negative Scenario - Invalid Email

		driver.get(url);
		Thread.sleep(2000);

		System.out.println("-------Negative Scenario with invalid email--------------");

		username = driver.findElement(By.id("email"));
		username.sendKeys("kirangmail.com");

		pwd = driver.findElement(By.id("password"));
		pwd.sendKeys("123456");

		signinbutton = driver.findElement(By.xpath("//*[@id='form']/div[3]/div/button"));

		signinbutton.click();

		Thread.sleep(2000);

		// Negative Scenario - Invalid Password

		driver.get(url);
		Thread.sleep(2000);

		System.out.println("-------Negative Scenario with invalid password--------------");

		username = driver.findElement(By.id("email"));
		username.sendKeys("kiran@gmail.com");

		pwd = driver.findElement(By.id("password"));
		pwd.sendKeys("123");

		signinbutton = driver.findElement(By.xpath("//*[@id='form']/div[3]/div/button"));

		signinbutton.click();

		Thread.sleep(2000);

		driver.quit();
	}
}
