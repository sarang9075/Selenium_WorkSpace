package com.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

import com.base.BrowserSetup;
import com.util.PropertiesRead;
import com.util.ScreenshotUtility;
import com.util.DataProviderUtility;

public class RegisterTest extends BrowserSetup {

	String registerUrl = "https://javabykiran.com/liveproject/pages/examples/register.html";

	@BeforeMethod
	public void setup() {
		PropertiesRead.readProperties();
		startBrowser();
		driver.get(registerUrl);
	}

	@Test
	public void registerPageTest() {
		Assert.assertTrue(driver.getTitle().contains("Registration"));
		Assert.assertTrue(driver.findElement(By.xpath("//button[contains(.,'Register')]")).isDisplayed());
	}

	@Test
	public void emptyRegisterTest() {
		driver.findElement(By.xpath("//button[contains(.,'Register')]")).click();
		Assert.assertTrue(driver.getCurrentUrl().contains("register.html"));
	}

	@Test(dataProvider = "registerData", dataProviderClass = DataProviderUtility.class)
	public void registerFormTest(String name, String mobile, String email, String password) {
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys(name);
		driver.findElement(By.xpath("//input[@placeholder='Mobile']")).sendKeys(mobile);
		driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys(email);
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(password);

		WebElement registerButton = driver.findElement(By.xpath("//button[contains(.,'Register')]"));
		Assert.assertTrue(registerButton.isEnabled());
	}

	@AfterMethod
	public void tearDown() {
		if (driver != null) {
			ScreenshotUtility.captureScreenshot(driver, "RegisterTest");
			closeBrowser();
		}
	}
}