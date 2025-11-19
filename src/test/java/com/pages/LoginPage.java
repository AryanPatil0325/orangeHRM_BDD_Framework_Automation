package com.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.base.BasePage;

public class LoginPage extends BasePage {

	@FindBy(name="username")
	WebElement username;
	
	@FindBy(name = "password")
	WebElement password;
	
	@FindBy(xpath=("//button[@type = 'submit']"))
	WebElement loginButton;
	
	
	public void enterUsername(String userName) {
		type(username,userName);
	}
	
	public void enterPass(String pass) {
		type(password,pass);
	}
	
	public void clickLogin() {
		click(loginButton);
	}
}
