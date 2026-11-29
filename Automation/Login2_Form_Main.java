package com.jbk;

public class Login2_Form_Main {
	public static void main(String[] args) throws InterruptedException {
		Login_Form_Test2 obj = new Login_Form_Test2();

		obj.positiveScenario();
		obj.invalidScenario();
		obj.closeBrowser();
	}
}
