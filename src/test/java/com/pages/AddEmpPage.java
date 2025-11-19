package com.pages;

import java.util.Map;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import com.base.BasePage;
import com.utils.ExcelReader;

public class AddEmpPage extends BasePage {

	String filePath = "src\\test\\resources\\Exceldata\\Emp_Data.xlsx";
	Map<String,String> empdata = ExcelReader.getcellData(filePath, "empData", 2);
	Actions action = new Actions(driver);
	
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[1]/div[1]/div/div/div[2]/div[1]/div[2]/input")
	WebElement firstName;
	
	@FindBy(name = "middleName")
	WebElement middleName;
	
	@FindBy(name = "lastName")
	WebElement lastName;
	
	@FindBy(xpath="//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[1]/div[2]/div/div/div[2]/input")
	WebElement empID;
	
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[2]/div/label/span")
	WebElement clickCheck;
	
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[3]/div/div[1]/div/div[2]/input")
	WebElement Cusername;
	
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[4]/div/div[1]/div/div[2]/input")
	WebElement pass;
	
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[4]/div/div[2]/div/div[2]/input")
	WebElement cpass;
	
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[3]/div/div[2]/div/div[2]/div[1]/div[2]/div/label/span")
	WebElement enabledstatus;
	
	@FindBy(xpath = "//input[@type='radio' and @value='2']")
	WebElement disabledstatus;
	
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/button[2]")
	WebElement saveButton;
	

	public void enterFullName() throws Exception {		
		wait.waitForElementClickable(firstName);
		click(firstName);
		type(firstName,empdata.get("FirstName"));
		Thread.sleep(2000);
		wait.waitForElementClickable(middleName);
		click(middleName);
		type(middleName,empdata.get("MiddleName"));
		Thread.sleep(2000);
		wait.waitForElementClickable(lastName);
		click(lastName);
		type(lastName,empdata.get("LastName"));
	}
	
	public void enterEmpID() throws Exception {
		wait.waitForElementClickable(empID);
//		click(empID);
		action.click(empID).keyUp(Keys.LEFT_CONTROL).sendKeys("a").keyDown(Keys.LEFT_CONTROL).sendKeys(Keys.BACK_SPACE).perform();
		Thread.sleep(1000);
		type(empID,empdata.get("EmployeeId"));
		
	}
	public void clickLog() {
		wait.waitForElementClickable(clickCheck);
		click(clickCheck);
		
	}
	
	public void enterUsername() throws Exception {
		Thread.sleep(2000);
		wait.waitForElementClickable(Cusername);
		type(Cusername,empdata.get("Username"));
	}
	
	public void clickEnabledStatus() throws Exception {
		wait.waitForElementClickable(enabledstatus);
		click(enabledstatus);
		Thread.sleep(5000);
	}
	
	public void clickDisabledStatus() {
		wait.waitForElementClickable(disabledstatus);
		click(disabledstatus);
	}
	
	public void enterPass() throws Exception {
		scrollToElement(pass);
		wait.waitForElementClickable(pass);
		type(pass,empdata.get("Password"));
	}
	
	public void enterConfirmPass() throws Exception {
		wait.waitForElementClickable(cpass);
		type(cpass,empdata.get("ConfirmPass"));
		Thread.sleep(5000);
	}
	
	public void clickSave() {
		wait.waitForElementClickable(saveButton);
		click(saveButton);
		
	}
}
