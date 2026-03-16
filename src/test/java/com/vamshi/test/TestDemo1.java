package com.vamshi.test;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import com.vamshi.base.BaseClass;

public class TestDemo1 extends BaseClass{
    
    @Test
    public void testCase1 () {
	String title = driver.getTitle();
	assertTrue(title.equals("OrangeHRM"), "Title is not expected");
    }

}
