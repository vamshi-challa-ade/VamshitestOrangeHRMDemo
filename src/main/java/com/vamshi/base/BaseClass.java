package com.vamshi.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.vamshi.actiondrivers.ActionDriverClass;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
    
    protected static Properties prop;
    protected static WebDriver driver;
    private static ActionDriverClass acDriver;

    @BeforeMethod
    public void setup() throws IOException {
	
	loadConfig();
	launchBrowser();
	
	//Implicit Waits
	int implicitWait = Integer.parseInt(prop.getProperty("implicitWait"));
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
	driver.manage().window().maximize();

	try {
	    driver.get(prop.getProperty("url"));
	}
	catch(Exception e){
	    System.out.println("No URL found ");
	    e.printStackTrace();
	}
	
	staticWait(implicitWait);
	
	//Initialize Action Driver Class
	if(acDriver != null) {
	    acDriver = new ActionDriverClass(driver);   
	    System.out.println("Action Driver Instance is created");
	}
    }
    
    @AfterMethod
    public void tearDown() {
	if(driver != null) {
	    try {
		driver.quit();
	    }
	    catch(Exception e){
		System.out.println("No Driver found actve to close");
		e.printStackTrace();
	    }
	}
	System.out.println("Nullyfying the Driver instance!!!");
	driver = null;
	acDriver = null;
    }
    

    public void loadConfig() throws IOException {
	
	prop = new Properties();
	FileInputStream fis = new FileInputStream("C:/OrangeHRMDemoTest/src/main/resources/config.properties");
	prop.load(fis);

    }
    
    private void launchBrowser() {
	
	String browser = prop.getProperty("browser");
	if(browser.equals("chrome")) {
	    WebDriverManager.chromedriver().setup();
	    driver = new ChromeDriver();
	}
	else if(browser.equals("edge")) {
	    WebDriverManager.edgedriver().setup();
	    driver = new EdgeDriver();
	}
	else {
	    throw new IllegalArgumentException("Browser is invalid!!!");
	}
    }
    
    public void staticWait(int waitTime) {
	LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(waitTime));
    }
    
    
    public static Properties getProp() {
        return prop;
    }

    public void setProp(Properties prop) {
        this.prop = prop;
    }
    
    public static WebDriver getDriver() {
       if(driver == null) {
	   System.out.println("WebDriver is not initialized");
	   throw new IllegalStateException("");
       }
       return driver;
    }

    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }
    
    public static ActionDriverClass getACDriver() {
	  if(driver == null) {
		System.out.println("ActionDriver is not initialized");
		throw new IllegalStateException("");
	   }
	  return acDriver;
	 }
    
}















