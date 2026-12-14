package com.util;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelSheetRead {

	public static String getData(String sheetName, int rowNum, int cellNum) {
		try {
			FileInputStream fis = new FileInputStream("src/test/resources/Login.xlsx");
			Workbook workbook = WorkbookFactory.create(fis);
			Sheet sheet = workbook.getSheet(sheetName);
			Row row = sheet.getRow(rowNum);

			DataFormatter formatter = new DataFormatter();
			String data = formatter.formatCellValue(row.getCell(cellNum));

			workbook.close();
			fis.close();

			return data;

		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	public static int getRowCount(String sheetName) {
		try {
			FileInputStream fis = new FileInputStream("src/test/resources/Login.xlsx");
			Workbook workbook = WorkbookFactory.create(fis);
			Sheet sheet = workbook.getSheet(sheetName);
			int count = sheet.getLastRowNum();

			workbook.close();
			fis.close();

			return count;
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}
}