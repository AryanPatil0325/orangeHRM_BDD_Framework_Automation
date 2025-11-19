package com.stepDefination;

import org.openqa.selenium.WebElement;

import com.pages.HomePage;
import com.utils.WaitUtils;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class LogoutSteps {

	WaitUtils wait;
	HomePage home;
	
	@When("User clicks on Profile Dropdown")
	public void user_clicks_on_profile_dropdown() throws Exception {
		home = new HomePage();
		home.clickDropdown();
	}

	@When("Clicks on Logout")
	public void clicks_on_logout() {
	    home.LogoutButton();
	}

	@Then("Logout successful")
	public void logout_successful() {
	    System.out.println("Logout Successful");
	}
}
