package fileReader;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;

public class ExcelFileReader {

    private static final Logger log = LogManager.getLogger(ExcelFileReader.class);
    private Workbook workbook;
    private Sheet sheet;

    static String filePath = System.getProperty("user.dir").concat(File.separator).concat("src").concat(File.separator)
            .concat("test").concat(File.separator).concat("resources").concat(File.separator).concat("ProductDetails.xlsx");



    public ExcelFileReader() {
        try {
            FileInputStream fis = new FileInputStream(filePath);
            workbook = new XSSFWorkbook(fis);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load Excel file: " + filePath);
        }
    }


    public String getCellData(String sheetName, int rowNum, int colNum) {
        sheet = workbook.getSheet(sheetName);
        Row row = sheet.getRow(rowNum);
        Cell cell = row.getCell(colNum);

        if (cell == null) return "";

        return cell.toString();
    }

    public int getRowCount(String sheetName) {
        sheet = workbook.getSheet(sheetName);
        return sheet.getLastRowNum();
    }

    public int getColumnCount(String sheetName) {
        sheet = workbook.getSheet(sheetName);
        Row row = sheet.getRow(0);
        return row.getLastCellNum();
    }



    public void setCellData(String sheetName, int rowNum, int colNum, String value) {
        try {
            sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                sheet = workbook.createSheet(sheetName);
            }

            Row row = sheet.getRow(rowNum);
            if (row == null) {
                row = sheet.createRow(rowNum);
            }

            Cell cell = row.getCell(colNum);
            if (cell == null) {
                cell = row.createCell(colNum);
            }

            cell.setCellValue(value);

            FileOutputStream fos = new FileOutputStream(filePath);
            workbook.write(fos);
            fos.close();

        } catch (Exception e) {
            throw new RuntimeException("Failed to write data to Excel");
        }
    }


    public void closeExcel() {
        try {
            workbook.close();
        } catch (Exception e) {
            log.error(e.getMessage());
        }
    }
}

