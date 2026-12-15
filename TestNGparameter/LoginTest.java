
package com.oop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.annotations.Parameters;

public class LoginTest {

	WebDriver driver;

	@BeforeMethod
	@Parameters({ "browsername", "url" })
	void browseropen(String brname, String ur) {

		if (brname.equals("Edge")) {
			driver = new EdgeDriver();

		} else if (brname.equals("Chrome")) {
			driver = new ChromeDriver();
		}

		driver.manage().window().maximize();
		driver.get(ur);
	}

	@Test
	@Parameters({ "email", "pwd" })
	void Login(String username, String Pass) {

		driver.findElement(By.id("email")).sendKeys(username);

		driver.findElement(By.id("password")).sendKeys(Pass);
	}
}
