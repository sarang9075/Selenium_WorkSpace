
package com.property;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Excel {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new EdgeDriver();

		driver.manage().window().maximize();

		driver.get("https://javabykiran.com/liveproject/index.html");

		FileInputStream fis = new FileInputStream("C:\\LaptopData\\TestingNotes\\login.xlsx");

		XSSFWorkbook workbook = new XSSFWorkbook(fis);

		XSSFSheet sh = workbook.getSheet("logindata");

		DataFormatter dd = new DataFormatter();

		int rowcnt = sh.getPhysicalNumberOfRows();

		for (int r = 0; r <= sh.getLastRowNum(); r++) {

			Row row = sh.getRow(r);

			if (row == null) {
				continue;
			}

			String username = dd.formatCellValue(row.getCell(0));
			String password = dd.formatCellValue(row.getCell(1));

			if (r == 0) {
				continue;
			}

			driver.findElement(By.id("email")).sendKeys(username);

			driver.findElement(By.id("password")).sendKeys(password);

			driver.findElement(By.xpath("//*[@id=\"form\"]/div[3]/div/button")).click();

			driver.findElement(By.id("email")).clear();

			driver.findElement(By.id("password")).clear();
		}

		workbook.close();
		fis.close();

		driver.quit();
	}
}
