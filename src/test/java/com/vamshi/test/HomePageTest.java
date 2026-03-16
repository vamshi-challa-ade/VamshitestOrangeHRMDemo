package com.vamshi.test;

import static org.testng.Assert.assertTrue;

import java.io.IOException;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.vamshi.base.BaseClass;
import com.vamshi.pages.HomePage;
import com.vamshi.pages.LoginPage;

public class HomePageTest extends BaseClass{

    public LoginPage loginPage;
    public HomePage homePage;
    
    @BeforeMethod
    public void setup() throws IOException {
	super.setup();
	this.loginPage = new LoginPage(driver);
	this.homePage = new HomePage(driver);
    }
    
    @Test
    public void verifyOrangeHRMLogo() {
	
	loginPage.login("Admin", "admin123");
	staticWait(5);
	assertTrue(homePage.verifyLogo());
    }
}
