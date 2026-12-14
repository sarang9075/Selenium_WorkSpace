package com.test;

import java.util.Properties;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.base.BrowserSetup;
import com.util.PropertiesRead;
import com.util.ScreenshotUtility;

public class LoginTest extends BrowserSetup {

	Properties prop;

	@BeforeMethod
	public void setup() {
		prop = PropertiesRead.readProperties();
		startBrowser();
		driver.get(prop.getProperty("url"));
	}

	@Test
	public void validLoginPageTest() {
		Assert.assertTrue(driver.findElement(By.id("email")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.id("password")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//button")).isDisplayed());
	}

	@Test
	public void emptyLoginTest() {
		driver.findElement(By.xpath("//button")).click();
		Assert.assertTrue(driver.getCurrentUrl().contains("index.html"));
	}

	@Test
	public void invalidEmailLoginTest() {
		driver.findElement(By.id("email")).sendKeys("wrongemail");
		driver.findElement(By.id("password")).sendKeys("wrongpassword");
		driver.findElement(By.xpath("//button")).click();

		Assert.assertTrue(driver.getCurrentUrl().contains("index.html"));
	}

	@AfterMethod
	public void tearDown() {
		if (driver != null) {
			ScreenshotUtility.captureScreenshot(driver, "LoginTest");
			closeBrowser();
		}
	}
}