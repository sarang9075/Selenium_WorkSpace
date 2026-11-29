package com.jbk;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeTask {
	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		// System.out.println(driver.getTitle());

		// System.out.println("Open to google");

		String title = driver.getTitle();
		// System.out.println("Website title" + title);

		if (title.equals("Google")) {
			System.out.println("Test pass");
		} else {
			System.out.println("Test Faile");
		}
		driver.quit();
	}
}
