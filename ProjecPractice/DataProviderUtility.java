package com.util;

import org.testng.annotations.DataProvider;

public class DataProviderUtility {

	@DataProvider(name = "loginData")
	public static Object[][] loginData() {
		int rows = ExcelSheetRead.getRowCount("Sheet1");
		Object[][] data = new Object[rows][2];

		for (int i = 1; i <= rows; i++) {
			data[i - 1][0] = ExcelSheetRead.getData("Sheet1", i, 0);
			data[i - 1][1] = ExcelSheetRead.getData("Sheet1", i, 1);
		}

		return data;
	}

	@DataProvider(name = "registerData")
	public static Object[][] registerData() {
		return new Object[][] { { "Sarang Test", "9876543210", "sarangtest1@gmail.com", "Test@123" },
				{ "Test User", "9876543211", "testuser2@gmail.com", "Test@123" },
				{ "Demo User", "9876543212", "demouser3@gmail.com", "Test@123" } };
	}

	@DataProvider(name = "addUserData")
	public static Object[][] addUserData() {
		return new Object[][] { { "Test One", "9876543210", "testone@gmail.com" },
				{ "Test Two", "9876543211", "testtwo@gmail.com" },
				{ "Test Three", "9876543212", "testthree@gmail.com" } };
	}
}