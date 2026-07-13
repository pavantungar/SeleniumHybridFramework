package com.automation.utilities;

import org.testng.annotations.DataProvider;

public class DataProviderUtil {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {

        return ExcelReader.getLoginData();
    }
}