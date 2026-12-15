package com.tka;

import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.text.SimpleDateFormat;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class ScreenShoot2 {
	public static void main(String[] args) throws IOException {
	WebDriver driver = new EdgeDriver();
	driver.manage().window().maximize();
	driver.get("https://javabykiran.com/liveproject/pages/examples/register.html");

	TakesScreenshot ts = (TakesScreenshot) driver;

	File capturedfile = ts.getScreenshotAs(OutputType.FILE);

	Date currentdate = new Date();

	SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-YYYY_hh-mm-ss");

	String filename = sdf.format(currentdate);

	String filepath = "src/test/resources/ScreenShot/register_" + filename + ".png";

	File destfile = new File(filepath);

	FileUtils.copyFile(capturedfile, destfile);

	System.out.println("Screenshot taken");
	
}
}
