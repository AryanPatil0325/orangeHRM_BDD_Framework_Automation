package com.stepDefination;

import com.pages.AddEmpPage;
import com.pages.HomePage;
import com.pages.PIMPage;

import io.cucumber.java.en.Then;

public class AddEmployeeSteps {
	PIMPage pim ;
	AddEmpPage addemp;
	HomePage home;

	@Then("user navigates to PIM")
	public void user_navigates_to_pim() {
	    pim = new PIMPage();
	    home = new HomePage();
	    addemp = new AddEmpPage();
	    home.clickPIM();
	}

	@Then("Clicks on add employee")
	public void clicks_on_add_employee() {
	    pim.clickAddEmp();
	}

	@Then("enters full name")
	public void enters_full_name() throws Exception {
	    addemp.enterFullName();
	}

	@Then("enter employee id")
	public void enter_employee_id() throws Exception {
	    addemp.enterEmpID();
	}

	@Then("clicks on create login details button")
	public void clicks_on_create_login_details_button() {
	    addemp.clickLog();
	}

	@Then("enter username")
	public void enters_username() throws Exception {
	    addemp.enterUsername();
	}

	@Then("selects status")
	public void selects_status() throws Exception {
	    addemp.clickEnabledStatus();
	    addemp.clickEnabledStatus();
	}

	@Then("enters password")
	public void enters_password() throws Exception {
	    addemp.enterPass();
	}

	@Then("re-enters password in confirm password field")
	public void re_enters_password_in_confirm_password_field() throws Exception {
	    addemp.enterConfirmPass();
	}

	@Then("clicks on save button")
	public void clicks_on_save_button() {
	    addemp.clickSave();
	}

}
