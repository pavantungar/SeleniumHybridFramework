package com.automation.pages;

import org.openqa.selenium.By;
import com.automation.utilities.WaitUtil;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    By txtUsername = By.id("user-name");
    By txtPassword = By.id("password");
    By btnLogin = By.id("login-button");

    public void enterUsername(String username) {
    	WaitUtil.waitForVisibility(driver, txtUsername);
        driver.findElement(txtUsername).sendKeys(username);
    }

    public void enterPassword(String password) {
    	WaitUtil.waitForVisibility(driver, txtPassword);
    	driver.findElement(txtPassword).sendKeys(password);
    }

    public void clickLogin() {
    	WaitUtil.waitForClickable(driver, btnLogin);
    	driver.findElement(btnLogin).click();
    }
    
    public String getErrorMessage() {
    	WaitUtil.waitForVisibility(driver, txtUsername);
        return driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
    }

}