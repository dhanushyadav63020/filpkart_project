package com.testrunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
@RunWith(Cucumber.class)
@CucumberOptions(
	features ="C:\\Users\\DELL\\eclipse-workspace\\FilpkartN-N1\\src\\test\\resources\\features\\searchpage.feature",
	glue= {"com.stepdefinition"},
	plugin= {
			"pretty",
			"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
	},
	monochrome = true)
public class Runner {  
	
}
 