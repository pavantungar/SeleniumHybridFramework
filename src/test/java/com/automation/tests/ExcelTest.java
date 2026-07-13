package com.automation.tests;

import org.testng.annotations.Test;

import com.automation.utilities.ExcelReader;

public class ExcelTest {

    @Test
    public void readExcelData() {

        Object[][] data = ExcelReader.getLoginData();

        for (int i = 0; i < data.length; i++) {

            System.out.println(
                    data[i][0] + " | " + data[i][1]
            );
        }
    }
}