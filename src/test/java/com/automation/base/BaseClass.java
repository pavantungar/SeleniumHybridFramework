package com.automation.base;

import org.openqa.selenium.WebDriver;

import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;
import com.automation.utilities.ConfigReader;

public class BaseClass {

	public static Logger log = LogManager.getLogger(BaseClass.class);

	public static WebDriver driver;

	ConfigReader config;

	@BeforeMethod
	public void setup() {

		config = new ConfigReader();

		log.info("Starting browser setup");
		log.info("Initializing browser");

		WebDriverManager.chromedriver().setup();

		ChromeOptions options = new ChromeOptions();

		options.addArguments("--disable-features=PasswordLeakDetection");
		options.addArguments("--disable-save-password-bubble");
		options.addArguments("--disable-notifications");
		options.addArguments("--disable-popup-blocking");

		Map<String, Object> prefs = new HashMap<>();
		prefs.put("credentials_enable_service", false);
		prefs.put("profile.password_manager_enabled", false);
		prefs.put("profile.password_manager_leak_detection", false);

		options.setExperimentalOption("prefs", prefs);

		driver = new ChromeDriver(options);

		log.info("Chrome browser launched");

		driver.manage().window().maximize();
		log.info("Browser window maximized");

		driver.get(config.getUrl());

	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
		log.info("Chrome browser terminated");
	}
}