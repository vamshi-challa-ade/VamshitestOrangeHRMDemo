package com.vamshi.test;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.vamshi.actiondrivers.ActionDriverClass;
import com.vamshi.base.BaseClass;

public class TestDemo2 extends BaseClass{
    
    @Test
    public void testMethod() {
	String userName = "Admin";
	String pass = "admin123";
	
	By userNameField = By.xpath("//input[@placeholder='Username']");
	By passField = By.xpath("//input[@placeholder='Password']");
	By submitButton = By.xpath("//button[@type='submit']");
	
	ActionDriverClass acClass = new ActionDriverClass(driver);
	acClass.enterText(passField, pass);
	acClass.enterText(userNameField, userName);
	acClass.click(submitButton);
	
	String expectedUrl = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
	acClass.waitUntilNextPage(expectedUrl);
	Assert.assertEquals(driver.getCurrentUrl(), expectedUrl);
    }
}
