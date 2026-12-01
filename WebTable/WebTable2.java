package com.jbk;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class WebTable2 {
	public static void main(String[] args) {

		WebDriver driver = new EdgeDriver();

		driver.manage().window().maximize();
		driver.get("https://practice.expandtesting.com/dynamic-table");
		WebElement table = driver.findElement(By.tagName("table"));
		List<WebElement> trow = table.findElements(By.tagName("tr"));

		System.out.println("No of Rows in table : " + trow.size());

		System.out.println(" --- Webtable Display ---");

		// for(int r = 0; r < trow.size(); r++)

		for (WebElement row : trow) {

			List<WebElement> tcol = row.findElements(By.tagName("td"));

			for (WebElement column : tcol) {

				System.out.print(column.getText() + " " + " " + " " + " ");

			}

			System.out.println();
		}

		driver.quit();
	}
}
