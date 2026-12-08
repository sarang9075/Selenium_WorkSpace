package com.tka;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class TestClass {
	@Test
	public void Test1() {
		System.out.println("Test 1");
	}

	@Test
	public void Test2() {
		System.out.println("Test 2");
	}

	@BeforeMethod
	public void beforeMethod() {
		System.out.println("Before Method Annotation");
	}

	@AfterMethod
	public void afterMethod() {
		System.out.println("After Method Annotation");
	}

	@BeforeClass
	public void beforeClass() {
		System.out.println("Before Class Annotation");
	}

	@AfterClass
	public void afterClass() {
		System.out.println("After Class Annotation");
	}

	@BeforeTest
	public void beforeTest() {
		System.out.println("Before Test Annotation");
	}

	@AfterTest
	public void afterTest() {
		System.out.println("After Test Annotation");
	}

	@BeforeSuite
	public void beforeSuite() {
		System.out.println("Before Suit Annotation");
	}

	@AfterSuite
	public void afterSuite() {
		System.out.println("After Suit Annotation");
	}

}
