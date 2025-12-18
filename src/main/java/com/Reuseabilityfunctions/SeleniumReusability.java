package com.Reuseabilityfunctions;

import java.io.File;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.aventstack.extentreports.reporter.FileUtil;
import com.baseclass.Library;

public class SeleniumReusability extends Library {
	Actions act=new Actions(driver);

	public SeleniumReusability(WebDriver driver) {
		this.driver=driver;
	}
	public void enterValue(WebElement element,String text) {
		try {
			element.sendKeys(text);
		}catch(Exception e) {
			System.out.println("No such element exception");
		}
	}
	public void Click(WebElement element) {
		try {
			element.click();
		}catch(Exception e) {
			System.out.println("No such element exception");
		}}
		
	public void getTitle() {
		try {
			System.out.println(driver.getTitle());
		
	}catch(Exception e) {
		System.out.println("couldnt get title");
	}
	}
	public void screenshot(String path) {
		TakesScreenshot ts=(TakesScreenshot) driver;
		File source=ts.getScreenshotAs(OutputType.FILE);
		try {
			FileUtils.copyFile(source,new File(path));
			
		}catch(Exception e) {
			System.out.println("screenshot not fount");
		}
	}
	public void MultipleGetText(List<WebElement> element) {
		List<WebElement> text=element;
		System.out.println(text.size());
		
		for(WebElement textcount:text) {
			String totallist=textcount.getText();
			System.out.println("*********************************************");
			System.out.println(totallist);
		}
	}
	public void Getvalue(WebElement element) {
		String Text=element.getText();
		System.out.println(Text);
	}
	public void dropdown(WebElement element,String text) {
		Select drp=new Select(element);
		drp.selectByValue(text);
		
	}
	
	public void scrolldown(WebElement element) {
	JavascriptExecutor js=(JavascriptExecutor) driver;
	js.executeScript("arguments[0].click();",element);
	}
	public void waits() throws Throwable {
		Thread.sleep(3000);
	}
	public void mousehour(WebElement element) {
		act=new Actions(driver);
		act.moveToElement(element).perform();
	}
	public void moveelement(WebElement element) {
		act.moveToElement(element).perform();
	}
}
