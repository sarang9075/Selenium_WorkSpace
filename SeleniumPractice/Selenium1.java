package com.jbk;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium1 {
	public static void main(String[] args) {

		// Create browser object
		WebDriver driver = new ChromeDriver();

		// Open website
		driver.get("https://www.google.com");

		// Open website
		System.out.println(driver.getTitle());
		// Close browser
		driver.quit();

	}
}
