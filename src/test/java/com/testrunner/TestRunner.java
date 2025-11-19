package com.testrunner;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		
		features = {"src/test/resources/Features"},
		glue = {"com.stepDefination"},
		tags = "@AddEmp"
		
		)

public class TestRunner extends AbstractTestNGCucumberTests{
	@DataProvider(parallel = false)
	 
	public Object[][] scenarios() {
 
		return super.scenarios();
 
	}
}