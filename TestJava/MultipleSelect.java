package com.jbk;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MultipleSelect {

	public static void main(String[] args) {

		WebDriver driver = new EdgeDriver();

		try {
			driver.manage().window().maximize();

			driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

			List<WebElement> dropdowns = wait.until(d -> d.findElements(By.tagName("select")));

			Select ss = null;

			for (WebElement element : dropdowns) {

				Select temp = new Select(element);

				if (temp.isMultiple()) {
					ss = temp;
					break;
				}
			}

			if (ss == null) {
				System.out.println("Multiple select dropdown not found!");
				return;
			}

			System.out.println("Multiple Select: " + ss.isMultiple());

			// Print all available options
			System.out.println("All Options:");

			List<WebElement> options = ss.getOptions();

			for (WebElement option : options) {
				System.out.println(option.getText());
			}

			// Select IntelliJ IDEA
			ss.selectByVisibleText("IntelliJ IDEA");

			// Select Eclipse
			ss.selectByVisibleText("Eclipse");

			// First selected option
			System.out.println("First Selected Option:");

			System.out.println(ss.getFirstSelectedOption().getText());

			// All selected options
			System.out.println("All Selected Options:");

			List<WebElement> selected = ss.getAllSelectedOptions();

			for (WebElement element : selected) {
				System.out.println(element.getText());
			}

			// Deselect Eclipse
			ss.deselectByVisibleText("Eclipse");

			System.out.println("After Deselect:");

			for (WebElement element : ss.getAllSelectedOptions()) {
				System.out.println(element.getText());
			}

		} catch (Exception e) {

			e.printStackTrace();

		} finally {

			driver.quit();

		}
	}
}