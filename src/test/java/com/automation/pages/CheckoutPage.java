package com.automation.pages;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.automation.utilities.WaitUtil;

public class CheckoutPage {

    WebDriver driver;
    

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        
    }

    By btnCheckout = By.id("checkout");
    By txtFirstName = By.id("first-name");
    By txtLastName = By.id("last-name");
    By txtZipCode = By.id("postal-code");
    By btnContinue = By.id("continue");
    By btnFinish = By.id("finish");
    By successMessage = By.className("complete-header");

    public void clickCheckout() {

    	WaitUtil.waitForClickable(driver, btnCheckout);
    	driver.findElement(btnCheckout).click();
    }

    public void enterFirstName(String firstName) {
    	WaitUtil.waitForVisibility(driver, txtFirstName);
    	driver.findElement(txtFirstName).sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
    	WaitUtil.waitForVisibility(driver, txtFirstName);
    	driver.findElement(txtLastName).sendKeys(lastName);
    }

    public void enterZipCode(String zipCode) {
    	WaitUtil.waitForVisibility(driver, txtFirstName);
    	driver.findElement(txtZipCode).sendKeys(zipCode);
    }

    public void clickContinue() {
    	WaitUtil.waitForClickable(driver, btnContinue);
    	driver.findElement(btnContinue).click();
    }

    public void clickFinish() {
    	WaitUtil.waitForClickable(driver, btnFinish);
    	driver.findElement(btnFinish).click();
    }

    public String getSuccessMessage() {
    	WaitUtil.waitForVisibility(driver, successMessage);

    	return driver.findElement(successMessage).getText();
    	
    }
}