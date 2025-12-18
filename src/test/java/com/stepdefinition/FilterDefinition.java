package com.stepdefinition;

import org.openqa.selenium.By;

import com.Reuseabilityfunctions.SeleniumReusability;
import com.baseclass.Library;
import com.pages.Filter_page;

import io.cucumber.java.en.*;

public class FilterDefinition extends Library{
	Filter_page fp;
	SeleniumReusability se;
	@Then("Select minimum and maximum Amount")
	public void select_minimum_and_maximum_amount() throws Throwable {
	    fp=new Filter_page(driver);
	   String beforefilter = driver.findElement(By.xpath("(//div[@class='col col-7-12'])[1]")).getText();
	   System.out.println("before filter:"+beforefilter);
	   fp.min();
	   se=new SeleniumReusability(driver);
	   se.waits();
	   fp.max();
	   se.waits();
	}

	@Then("Select the brand")
	public void select_the_brand() throws Throwable {
	   fp.brand();
	   se.waits();
		
	}

	@Then("Select the ram")
	public void select_the_ram() throws Throwable {
	    fp.ram();
	    se.waits();
	}

	@Then("Select the battery capacity")
	public void select_the_battery_capacity() throws Throwable {
	   fp.clickbattery();
	   se.waits();
	}

	@Then("It should display the relavant result")
	public void it_should_display_the_relavant_result() {
	   System.out.println("*************************************************************");
	   String afterfilter=driver.findElement(By.xpath("//div[text()='vivo V9 Youth (Black, 32 GB)']")).getText();
	   System.out.println("after filter:"+afterfilter);
	   
	}


}
