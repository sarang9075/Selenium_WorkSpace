package com.jbk;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Frame {
	public static void main(String[] args) throws InterruptedException {
    WebDriver driver = new EdgeDriver();
    driver.manage().window().maximize();
    driver.get("https://demo.automationtesting.in/Frames.html");
    WebElement Mainpagetext = driver.findElement(By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/h1"));
    System.out.println(Mainpagetext.getText());
    
    WebElement frameelement = driver.findElement(By.xpath("//*[@id=\"singleframe\"]"));

    driver.switchTo().frame(frameelement);

    Thread.sleep(1000);

    System.out.println(driver.findElement(By.xpath("/html/body/section/div/h5")).getText());

    Thread.sleep(1000);

    driver.findElement(By.xpath("/html/body/section/div/div/div/input")).sendKeys("TKA");

    Thread.sleep(1000);

    driver.switchTo().defaultContent();

    System.out.println(Mainpagetext.getText());
}
}
