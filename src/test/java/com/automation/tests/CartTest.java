package com.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automation.base.BaseClass;
import com.automation.pages.CartPage;
import com.automation.pages.LoginPage;
import com.automation.utilities.ConfigReader;

public class CartTest extends BaseClass {

    ConfigReader config = new ConfigReader();

    @Test
    public void verifyAddProductToCart() {

        LoginPage login = new LoginPage(driver);

        login.enterUsername(config.getUsername());
        login.enterPassword(config.getPassword());
        login.clickLogin();

        CartPage cart = new CartPage(driver);

        cart.clickAddToCart();
        cart.clickCartIcon();

        String itemName = cart.getCartItemName();

        Assert.assertEquals(
                itemName,
                "Sauce Labs Backpack",
                "Product not added to cart"
        );
    }
}