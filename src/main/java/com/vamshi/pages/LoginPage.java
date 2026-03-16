package com.vamshi.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.vamshi.actiondrivers.ActionDriverClass;
import com.vamshi.base.BaseClass;

public class LoginPage {

    private ActionDriverClass actionDriver;
   	
    private By userNameField = By.xpath("//input[@placeholder='Username']");
    private By passField = By.xpath("//input[@placeholder='Password']");
    private By submitButton = By.xpath("//button[@type='submit']");
    private By errorMessage = By.xpath("//p[text()='Invalid credentials']");
    private By loginPage = By.xpath("//h5[text()='Login']");
    
//    public LoginPage(WebDriver driver) {
//	this.actionDriver = new ActionDriverClass(driver);
//    }
    public LoginPage(WebDriver driver) {
	this.actionDriver = BaseClass.getACDriver();
    }
    public void verifyLoginpage() {
	actionDriver.waitForElementToBeVisibile(loginPage);
	actionDriver.isDisplayed(loginPage);
	System.out.println("Able to View Home page!!!");
    }
    public void login(String username, String password) {
	actionDriver.enterText(userNameField, username);
	actionDriver.enterText(passField, password);
	actionDriver.click(submitButton);
    }
       
    public boolean isErrorMessageDisplayed() {
	return actionDriver.isDisplayed(errorMessage);
    }
    
    public String getErrorMessagetext() {
	return actionDriver.getText(errorMessage);
    }
}
