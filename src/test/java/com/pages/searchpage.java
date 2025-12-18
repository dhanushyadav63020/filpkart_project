package com.pages;

import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Reuseabilityfunctions.SeleniumReusability;
import com.baseclass.Library;

public class searchpage extends Library{
	SeleniumReusability se;
	public searchpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath = "//input[@name='q']")WebElement Searchtext;
	@FindBy(xpath = "//html[@lang='en-IN'] ")WebElement Homepage;
	@FindBy(xpath = "//html[@lang='en']")WebElement searchresult;
	@FindBy(xpath = "//div[@class='col col-7-12']")List<WebElement> Entireresult;
	@FindBy(xpath = "(//div[@class='col col-7-12'])[3]")WebElement thirdresult;
	public void Search(String Text) {
	se=new SeleniumReusability(driver);
	se.enterValue(Searchtext,Text);	
}
	public void Clicksearch() {
		Searchtext.sendKeys(Keys.ENTER);
	}
	public void homescreen() {
		System.out.println(Homepage.isDisplayed());
	}
	public void Result() {
		System.out.println(searchresult.isDisplayed());
		System.out.println(driver.getTitle());
	}
	public void printentierresult() {
		se.MultipleGetText(Entireresult);
	}
	public void print3rdresult() {
		se.Getvalue(thirdresult);
	}
	
}
	
