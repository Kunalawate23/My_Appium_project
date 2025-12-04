package com.util;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class ExcelReader {
    public static List<Map<String, String>> readExcel(String filePath, String sheetName) throws Exception {
        FileInputStream fis = new FileInputStream(filePath);
        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheet(sheetName);
        List<Map<String, String>> data = new ArrayList<>();

        Row headerRow = sheet.getRow(0);
        int totalRows = sheet.getPhysicalNumberOfRows();
        int totalCols = headerRow.getPhysicalNumberOfCells();

        for (int i = 1; i < totalRows; i++) {
            Row currentRow = sheet.getRow(i);
            Map<String, String> rowData = new HashMap<>();
            for (int j = 0; j < totalCols; j++) {
                Cell headerCell = headerRow.getCell(j);
                Cell dataCell = currentRow.getCell(j);
                rowData.put(headerCell.getStringCellValue(), dataCell != null ? dataCell.toString() : "");
            }
            data.add(rowData);
        }

        workbook.close();
        fis.close();
        return data;
    }
}
