package com.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.base.BasePage;

public class HomePage extends BasePage {

	@FindBy(xpath="//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[3]/ul/li/span/i")
	WebElement dropdown;
	
	@FindBy(linkText = "Logout")
	WebElement logoutButton;
	
	@FindBy(xpath = "//*[text()='PIM']")
	WebElement PIM; 
	
	public void clickDropdown() {
		wait.waitForElementClickable(dropdown);
		click(dropdown);
	}
	
	public void LogoutButton() {
		wait.waitForElementVisible(logoutButton);
		click(logoutButton);
	}
	
	public void clickPIM() {
		wait.waitForElementClickable(PIM);
		click(PIM);
	}
}
