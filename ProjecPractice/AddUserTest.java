package com.test;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.base.BrowserSetup;
import com.util.PropertiesRead;
import com.util.ScreenshotUtility;

public class AddUserTest extends BrowserSetup {

    @BeforeMethod
    public void setup() {
        PropertiesRead.readProperties();
        startBrowser();

        driver.get(PropertiesRead.getProperty("url"));

        driver.findElement(By.id("email"))
              .sendKeys(PropertiesRead.getProperty("validEmail"));

        driver.findElement(By.id("password"))
              .sendKeys(PropertiesRead.getProperty("validPassword"));

        driver.findElement(By.xpath("//button")).click();
    }

    @Test
    public void dashboardTest() {
        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
    }

    @Test
    public void addUserNavigationTest() {
        driver.findElement(By.xpath("//*[contains(normalize-space(),'Users')]")).click();
        driver.findElement(By.xpath("//*[contains(normalize-space(),'Add User')]")).click();

        Assert.assertTrue(driver.getPageSource().contains("Add User"));
    }

    @Test
    public void addUserFormTest() {
        driver.findElement(By.xpath("//*[contains(normalize-space(),'Users')]")).click();
        driver.findElement(By.xpath("//*[contains(normalize-space(),'Add User')]")).click();

        Assert.assertTrue(driver.findElement(By.tagName("form")).isDisplayed());
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            ScreenshotUtility.captureScreenshot(driver, "AddUserTest");
            closeBrowser();
        }
    }
}