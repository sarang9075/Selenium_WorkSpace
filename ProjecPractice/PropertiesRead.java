
package com.util;

import java.io.FileInputStream;
import java.util.Properties;

public class PropertiesRead {

	public static Properties prop;

	public static Properties readProperties() {
		prop = new Properties();

		try {
			FileInputStream fis = new FileInputStream("src/test/resources/data.properties");
			prop.load(fis);
			fis.close();
		} catch (Exception e) {
			throw new RuntimeException(e);
		}

		return prop;
	}

	public static String getProperty(String key) {
		if (prop == null) {
			readProperties();
		}
		return prop.getProperty(key);
	}
}