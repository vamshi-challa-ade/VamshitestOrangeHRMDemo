package com.vamshi.pages;

import java.util.List;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.vamshi.actiondrivers.ActionDriverClass;

public class HomePage {

    private ActionDriverClass actionDriver;
    private WebDriver driver;
    
    private By adminOption = By.xpath("//span[text()='Admin']");
    private By userOption = By.className("oxd-userdropdown-name");
    private By logoutOption = By.xpath("//a[text()='Logout']");
    private By orangeHRMLogo = By.xpath("//div[@class='oxd-brand-banner']//img");
    
    public HomePage(WebDriver driver) {
	this.driver = driver;
	this.actionDriver = new ActionDriverClass(driver);
    }
    
    public boolean adminTabVisible() {
	actionDriver.waitForElementToBeVisibile(adminOption);
	return actionDriver.isDisplayed(adminOption);
    }
    
    public boolean verifyLogo() {
	actionDriver.waitForElementToBeVisibile(orangeHRMLogo);
	return actionDriver.isDisplayed(orangeHRMLogo);
    }
    
    public void clickLogout() {
	actionDriver.click(userOption);
	actionDriver.waitForElementToBeVisibile(logoutOption);
	actionDriver.click(logoutOption);
    }
}
