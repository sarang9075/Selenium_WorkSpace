package com.tka;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtendReportTest {
	public static void main(String[] args) {
		ExtentReports extent = new ExtentReports();
		ExtentTest etest = extent.createTest("Login Test");

		ExtentSparkReporter esr = new ExtentSparkReporter("src/test/resources/reports" + "/kiranacademytest.html");
		extent.attachReporter(esr);

		esr.config().setDocumentTitle("Kiran academy Test Report");
		esr.config().setReportName("Login Page Scenarios Test");
		esr.config().getTimeStampFormat();
		esr.config().setTheme(Theme.DARK);
		extent.setSystemInfo("Tester", "Sarang Gote");

		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		etest.log(Status.PASS, "Browser is Open");
		driver.get("https://javabykiran.com/liveproject/index.html");

		etest.log(Status.PASS, "Webpage Open");
		driver.findElement(By.id("email")).sendKeys("KiranAcedmy");
		driver.findElement(By.id("password")).sendKeys("123456");
		driver.findElement(By.xpath("//*[@id=\"form\"]/div[3]/div/button")).click();

		if ("JavaByKiran | Dashboard".equals(driver.getTitle())) {
			etest.log(Status.PASS, "login sucssesful with walid detials");

		} else {
			etest.log(Status.FAIL, "Loggin Failed Expected Title is not get");
		}
		extent.flush();

		System.out.println("Report Genrated");

	}
}
