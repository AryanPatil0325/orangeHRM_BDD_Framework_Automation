package com.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.base.BasePage;

public class PIMPage extends BasePage {

	@FindBy(linkText = "Add Employee")
	WebElement addEmp;
	
	public void clickAddEmp() {
		wait.waitForElementClickable(addEmp);
		click(addEmp);
	}
}
