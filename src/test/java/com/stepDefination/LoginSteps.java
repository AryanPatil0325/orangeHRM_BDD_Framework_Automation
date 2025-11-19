package com.stepDefination;

import com.base.BasePage;
import com.base.DriverManager;
import com.pages.LoginPage;
import com.utils.WaitUtils;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

	LoginPage login;
	
	@Given("User is on Login Page")
	public void user_is_on_login_page() {
//	    DriverManager.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    login = new LoginPage();
	}

	@When("I enter {string} and {string}")
	public void i_enter_and(String username, String password) {
	    login.enterUsername(username);
	    login.enterPass(password);
	    login.clickLogin();
	}

	@Then("Login is successful")
	public void login_is_successful() throws InterruptedException {
	    System.out.println("Login Successfull");
	    Thread.sleep(5000);
//	    DriverManager.teardown();
	}

}