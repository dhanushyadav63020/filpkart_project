package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Reuseabilityfunctions.SeleniumReusability;
import com.baseclass.Library;

public class Filter_page extends Library {
	SeleniumReusability se;
public  Filter_page(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver,this);
}
	 @FindBy(xpath = "(//select[@class='hbnjE2'])[1]") WebElement Minimum;
	 @FindBy(xpath = "(//select[@class='hbnjE2'])[2]") WebElement Maximum;
	 @FindBy(xpath = "//div[text()='vivo']") WebElement Brand;
	 @FindBy(xpath = "//div[text()='4 GB']")WebElement Ram;
	 @FindBy(xpath = "//div[text()='Battery Capacity']") WebElement BatteryRow;
	 @FindBy(xpath = "//div[text()='3000 - 3999 mAh']")WebElement Batterycapacity;
	 
	 public void min() {
		 se=new SeleniumReusability(driver);
		 se.dropdown(Minimum,"10000");
	 }
	 public void max() {
		 se=new SeleniumReusability(driver);
		 se.dropdown(Maximum,"20000");
	 }
	 public void brand() {
		 se=new SeleniumReusability(driver);
		 se.Click(Brand);
	 }
	 public void ram() {
		 se=new SeleniumReusability(driver);
		 se.Click(Ram);
	 
	 }
	 public void clickbattery() {
		 se=new SeleniumReusability(driver);
		 se.scrolldown(BatteryRow);
		 se.Click(Batterycapacity);
	 }
}
