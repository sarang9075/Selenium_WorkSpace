package com.tka;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class SimpleAlerTest {
public static void main(String[] args) {
	
	WebDriver driver = new EdgeDriver();
	driver.manage().window().maximize();
	
   driver.get("https://www.tutorialspoint.com/selenium/practice/alerts.php");
   
}
}
