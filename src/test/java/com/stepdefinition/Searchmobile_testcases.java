package com.stepdefinition;

import java.io.IOException;

import com.baseclass.Library;
import com.pages.searchpage;

import io.cucumber.java.en.*;

public class Searchmobile_testcases extends Library{

	public searchpage sp;

	@Given("Launch the filpkart application")
	public void launch_the_filpkart_application() throws IOException {
	  launchapplication();  
	}

	@When("close the popup")
	public void close_the_popup() {
	System.out.println(driver.getTitle());    
	}

	@Then("It should navigate to the home page")
	public void it_should_navigate_to_the_home_page() {
	  sp=new searchpage(driver);
	  sp.homescreen();
	}

	@Given("User enter the text in the search feild")
	public void user_enter_the_text_in_the_search_feild() {
	   sp.Search("Mobiles"); 
	}

	@When("Clicks the search button")
	public void clicks_the_search_button() {
	 sp.Clicksearch();   
	}

	@Then("It should navigate to the search result page and displayed the relevent detailes")
	public void it_should_navigate_to_the_search_result_page_and_displayed_the_relevent_detailes() {
	   sp.Result();
	}
	@Then("Extract the results and print in console")
	public void extract_the_results_and_print_in_console() {
	    sp.print3rdresult();
	    System.out.println("*********************************************");
	}

	@Then("Print the third result and keep it in console")
	public void print_the_third_result_and_keep_it_in_console() {
	 sp.printentierresult();   
	}
}
