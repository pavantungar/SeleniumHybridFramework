package com.automation.utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.automation.base.BaseClass;

public class ExcelReader {

    public static Object[][] getLoginData() {

        Object[][] data = null;

        try {
            FileInputStream fis = new FileInputStream("src/test/resources/testdata.xlsx");

            XSSFWorkbook workbook = new XSSFWorkbook(fis);

            XSSFSheet sheet = workbook.getSheet("LoginData");

            int rows = sheet.getPhysicalNumberOfRows();

            int cols = sheet.getRow(0).getPhysicalNumberOfCells();

            data = new Object[rows - 1][cols];

            for (int i = 1; i < rows; i++) {

                for (int j = 0; j < cols; j++) {

                    data[i - 1][j] = sheet.getRow(i).getCell(j).getStringCellValue();
                }
            }

            workbook.close();

        } catch (IOException e) {
            e.printStackTrace();
        }

        return data;
    }
}