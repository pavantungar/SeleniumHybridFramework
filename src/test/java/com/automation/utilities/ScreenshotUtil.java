package com.automation.utilities;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.google.common.io.Files;

public class ScreenshotUtil {

    public static void captureScreenshot(WebDriver driver, String testName) {

        TakesScreenshot ts = (TakesScreenshot) driver;

        File sourceFile = ts.getScreenshotAs(OutputType.FILE);

        File destinationFile = new File("screenshots/" + testName + ".png");

        try {
            Files.copy(sourceFile, destinationFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}