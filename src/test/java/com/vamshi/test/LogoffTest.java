package com.vamshi.test;

import static org.testng.Assert.assertTrue;

import java.io.IOException;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.vamshi.base.BaseClass;
import com.vamshi.pages.HomePage;
import com.vamshi.pages.LoginPage;

public class LogoffTest extends BaseClass{

    private LoginPage loginPage;
    private HomePage homePage;
    
    @BeforeMethod
    public void setup() throws IOException {
	super.setup();
	loginPage = new LoginPage(driver);
	homePage = new HomePage(driver);
    }
    
    @Test
    public void verifyLoginAndLogOffOp() {
	loginPage.login("Admin", "admin123");
	staticWait(5);
	assertTrue(homePage.adminTabVisible(), "Admin Tab is not displayed!!!");
	staticWait(5);
	homePage.clickLogout();
	loginPage.verifyLoginpage();
	staticWait(5);
    }
    
    @Test
    public void invalidLoginTest() {
	loginPage.login("username", "password");
	staticWait(5);
	assertTrue(loginPage.isErrorMessageDisplayed());
    }
}
