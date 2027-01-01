package Utility;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ExcelUtility {
    FileInputStream fis;
    FileOutputStream fos;
    XSSFWorkbook wb;
    XSSFSheet sheet;
    XSSFRow row;
    XSSFCell cell;

    public int getRowCount(String path, String sheetName) throws IOException {
        fis = new FileInputStream(path);
        wb = new XSSFWorkbook(fis);
        sheet = wb.getSheet(sheetName);

        int lastRow = sheet.getLastRowNum();

        fis.close();
        return lastRow;
    }

    public int getColCount(String path, String sheetName, int rowNum) throws IOException {
        fis = new FileInputStream(path);
        wb = new XSSFWorkbook(fis);
        sheet = wb.getSheet(sheetName);

        int lastCell = sheet.getRow(rowNum).getLastCellNum();
        fis.close();
        return lastCell;
    }

    public String getData(String path, String sheetName, int rowNum, int cellNum) throws IOException {
        fis = new FileInputStream(path);
        wb = new XSSFWorkbook(fis);
        sheet = wb.getSheet(sheetName);

        DataFormatter dataFormat = new DataFormatter();
        String data = dataFormat.formatCellValue(sheet.getRow(rowNum).getCell(cellNum));

//        String data = sheet.getRow(rowNum).getCell(cellNum).toString();

        fis.close();
        return data;
    }

    public void setData(String path, String sheetName, int rowNum, int cellNum, String cellValue) throws IOException {
        fis = new FileInputStream(path);
        wb = new XSSFWorkbook(fis);
        sheet = wb.getSheet(sheetName);

        if(sheet.getRow(rowNum) == null) {
            row = sheet.createRow(rowNum);
        }

        else {
            row = sheet.getRow(rowNum);
        }

        if(row.getCell(cellNum) == null) {
            cell = row.createCell(cellNum);
        }

        else {
            cell = row.getCell(cellNum);
        }

        cell.setCellValue(cellValue);
        fis.close();

        fos = new FileOutputStream(path);
        wb.write(fos);
        fos.close();
    }
}