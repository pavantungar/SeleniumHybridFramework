package com.automation.tests;


import org.testng.Assert;

import org.testng.annotations.Listeners;
import com.automation.listeners.TestListener;

import org.testng.annotations.Test;


import com.automation.base.BaseClass;
import com.automation.pages.LoginPage;
import com.automation.utilities.ConfigReader;
import com.automation.utilities.DataProviderUtil;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


@Listeners(TestListener.class)
public class LoginTest extends BaseClass {
	
	public static Logger log = LogManager.getLogger(LoginTest.class);
    
	
	 ConfigReader config = new ConfigReader();
	 

    @Test(priority=1)
    public void verifyLogin() {
    	
    	
    	log.info("Valid login test started");
        LoginPage login = new LoginPage(driver);
        
       login.enterUsername(config.getUsername());
       log.info("Entered valid username");

        login.enterPassword(config.getPassword());
        log.info("Entered valid password");

        login.clickLogin();
        log.info("Clicked on login button");

        
        
        String currenturl = driver.getCurrentUrl();
        
        System.out.println("Current URL: " + currenturl);

       
        
        Assert.assertTrue(
              currenturl.contains("inventory"),"Inventory should contain on the dasboard"
        );
        
        log.info("Valid login test passed");
         

    }
    @Test(priority=2)
    public void verifyInvalidLogin() {

        LoginPage login = new LoginPage(driver);

        login.enterUsername("wrong_user");
        log.info("Entered invalid username");
        
        login.enterPassword("wrong_password");
        log.info("Entered invalid password");
        login.clickLogin();
        log.info("Clicked on login button");

        String errorMessage = login.getErrorMessage();

        Assert.assertTrue(
                errorMessage.contains("Username and password do not match"),
                "Error message not displayed for invalid login"
        );
    }
    @Test(dataProvider = "loginData",
    	      dataProviderClass = DataProviderUtil.class)
    	public void verifyLoginWithExcelData(String username,
    	                                     String password) {

    	    System.out.println(username + " | " + password);
    	    log.info("excel credential added");
    	    
    	}
   
    
    
    
}