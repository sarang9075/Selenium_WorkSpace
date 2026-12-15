package com.jbk;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class BrokenLinks {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://javabykiran.com/liveproject/index.html");

		List<WebElement> allLinks = driver.findElements(By.tagName("a"));
		System.out.println("Total links: " + allLinks.size());

		for (WebElement allurl : allLinks) {
			String brokenlinks = allurl.getAttribute("href");

			if (brokenlinks == null || brokenlinks.isEmpty()) {
				System.out.println("URL is empty or null");
				continue;
			}

			try {
				URL ur = new URL(brokenlinks);
				HttpURLConnection htturl = (HttpURLConnection) ur.openConnection();
				htturl.setConnectTimeout(3000);
				htturl.connect();

				if (htturl.getResponseCode() >= 400) {
					System.out.println(brokenlinks + " --> Broken Link (Status: " + htturl.getResponseCode() + ")");
				} else {
					System.out.println(brokenlinks + " --> Valid Link (Status: " + htturl.getResponseCode() + ")");
				}
			} catch (Exception e) {
				System.out.println(brokenlinks + " --> Exception: " + e.getMessage());
			}
		}

		driver.quit();
	}
}
