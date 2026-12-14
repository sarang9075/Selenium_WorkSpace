package com.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserSetup {

	public static WebDriver driver;

	public static void startBrowser() {
		String browser = com.util.PropertiesRead.getProperty("browser");

		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else {
			driver = new EdgeDriver();
		}

		driver.manage().window().maximize();
	}

	public static void closeBrowser() {
		if (driver != null) {
			driver.quit();
		}
	}
}