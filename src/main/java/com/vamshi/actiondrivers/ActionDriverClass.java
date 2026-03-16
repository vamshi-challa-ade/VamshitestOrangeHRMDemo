package com.vamshi.actiondrivers;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.vamshi.base.BaseClass;

public class ActionDriverClass {
    
    private WebDriver driver;
    private WebDriverWait wait;
    
    public ActionDriverClass(WebDriver driver) {
	this.driver = driver;
	int explicitWait = Integer.parseInt(BaseClass.getProp().getProperty("explicitWait"));
	this.wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
	System.out.println("WebDriver Instance is created!!!!");
    }
    
    private void waitForElementToBeClickable(By by) {
	try {
	    wait.until(ExpectedConditions.elementToBeClickable(by));
	} catch (Exception e) {
	    System.out.println("Element is not Clickable - "+e.getMessage());
	}
    }
    
    public void waitForElementToBeVisibile(By by) {
	try {
	    wait.until(ExpectedConditions.visibilityOfElementLocated(by));
	} catch (Exception e) {
	    System.out.println("Element is not visible - "+e.getMessage());
	}
	
    }
    
    public void waitUntilNextPage(String url) {
	try {
	    wait.until(ExpectedConditions.urlContains(url));
	}
	catch(Exception e) {
	    System.out.println("URL is not matching");
	}
    }
    
    public void click(By by) {
	try {
	    waitForElementToBeClickable(by);
	    driver.findElement(by).click();
	} catch (Exception e) {
	    System.out.println("Unable to click Element - "+e.getMessage());
	}
    }
    
    public void enterText(By by, String text) {
	try {
	    waitForElementToBeVisibile(by);
	    driver.findElement(by).sendKeys(text);
	}
	catch(Exception e){
	    System.out.println("Unable to send Text - "+e.getMessage());
	}
    }
    
    public String getText(By by) {
	try {
	    waitForElementToBeVisibile(by);
	    return driver.findElement(by).getText();
	} catch (Exception e) {
	    System.out.println("Element is not Visible"+e.getMessage());
	    return null;
	}
    }
    
    public Boolean compareText(By by, String expectedText) {
	String actualText = getText(by);
	return actualText.equals(expectedText);
    }
    
    public void scrollToElement(By by) {
	try {
	    JavascriptExecutor js = (JavascriptExecutor)driver;
	    js.executeScript("argument[0].scrollIntoView(true);", driver.findElement(by));
	} catch (Exception e) {
	    System.out.println("Element is not Found - "+e.getMessage());
	}
    }

    public boolean isDisplayed(By by) {
	
	try {
	    wait.until(ExpectedConditions.visibilityOfElementLocated(by));
	    return driver.findElement(by).isDisplayed();
	} catch(Exception e) {
	    return false;
	}
	
    }
    
 }
