package com.util;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.apache.commons.io.FileUtils;

public class ScreenshotUtility {

	public static void captureScreenshot(WebDriver driver, String testName) {
		String date = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File destination = new File("src/test/resources/screenshot/" + testName + "_" + date + ".png");

		try {
			FileUtils.copyFile(source, destination);
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}
}