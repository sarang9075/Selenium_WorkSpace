
package com.jbk;

public class RegisterMain {

	public static void main(String[] args) throws InterruptedException {

		RegisterPage obj = new RegisterPage();

		obj.positiveScenario();
		obj.invalidScenario();
		obj.closeBrowser();
	}
}
