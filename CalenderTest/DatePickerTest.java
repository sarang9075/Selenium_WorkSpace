package com.tka;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class DatePickerTest {
	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://practice-automation.com/calendars/");
		WebElement date = driver.findElement(By.id("g1065-1-selectorenteradate"));
		date.sendKeys("2024-12-02");
	}

}
