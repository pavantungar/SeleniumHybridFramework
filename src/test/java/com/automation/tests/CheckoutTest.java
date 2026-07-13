package com.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automation.base.BaseClass;
import com.automation.pages.CartPage;
import com.automation.pages.CheckoutPage;
import com.automation.pages.LoginPage;
import com.automation.utilities.ConfigReader;

public class CheckoutTest extends BaseClass {

    ConfigReader config = new ConfigReader();

    @Test
    public void verifyCheckoutProcess() throws Exception {

        LoginPage login = new LoginPage(driver);

        login.enterUsername(config.getUsername());
        login.enterPassword(config.getPassword());
        login.clickLogin();

        CartPage cart = new CartPage(driver);

        cart.clickAddToCart();
        cart.clickCartIcon();

        CheckoutPage checkout = new CheckoutPage(driver);

        checkout.clickCheckout();
        
        System.out.println("URL After Checkout Click: " + driver.getCurrentUrl());
        System.out.println("Page contains first-name: " + driver.getPageSource().contains("first-name"));


        checkout.enterFirstName("Pavan");
        checkout.enterLastName("Patil");
        checkout.enterZipCode("410218");

        checkout.clickContinue();
        System.out.println("Page contains first-name: " + driver.getPageSource().contains("finish"));
        
        checkout.clickFinish();

        String successMsg = checkout.getSuccessMessage();

        System.out.println("Success Message: " + successMsg);

        Assert.assertEquals(
                successMsg,
                "Thank you for your order!"
        );
    }
}