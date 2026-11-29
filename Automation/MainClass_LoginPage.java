package com.jbk;

public class MainClass_LoginPage {
	public static void main(String[] args) throws Exception {
		Login_Page_Test obj = new Login_Page_Test();

		obj.positiveScenario();

		obj.invalidEmailScenario();

		obj.invalidPasswordScenario();

		obj.closeBrowser();
	}
}
