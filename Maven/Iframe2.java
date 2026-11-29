package com.jbk;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Iframe2 {
public static void main(String[] args) {
	WebDriver driver = new EdgeDriver();
    driver.manage().window().maximize();
    driver.get("https://demo.automationtesting.in/Frames.html");
    
    WebElement Mainpagetext = driver.findElement(By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/h1"));
    System.out.println(Mainpagetext.getText());
}
}
