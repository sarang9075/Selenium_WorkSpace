package com.tka;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class TakeScreenSHoot {

	public static void main(String[] args) throws IOException {

		WebDriver driver = new EdgeDriver();

		driver.manage().window().maximize();

		driver.get("https://javabykiran.com/liveproject/index.html");

		TakesScreenshot ts = (TakesScreenshot) driver;

		File capturedfile = ts.getScreenshotAs(OutputType.FILE);

		File destinationfile = new File("src/test/resources/ScreenShoot/loginpage.png");

		FileUtils.copyFile(capturedfile, destinationfile);

		System.out.println("Screenshot is captured");

	}
}