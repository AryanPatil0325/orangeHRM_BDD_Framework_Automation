package com.stepDefination;

import com.base.DriverManager;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

	@Before
	public void setup() {
		DriverManager.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	
	@After
	public void quitBrowser() {
		DriverManager.teardown();
	}
}
