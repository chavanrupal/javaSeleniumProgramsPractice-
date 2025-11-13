package Test_rupal.Java_practice;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class
ExcelFileReader {
    public static void main(String[] args) throws IOException {
        // Open the Excel file
        // Open the Excel file
        String filePath = "path/to/excel/file.xlsx";
        FileInputStream fis = new FileInputStream(filePath);

// Create an object of the XSSFWorkbook class
        XSSFWorkbook workbook = new XSSFWorkbook(fis);

// Access the sheet and row data
        Sheet sheet = workbook.getSheet("Sheet1");
        Row row = sheet.getRow(0);

// Read the cell data
        Cell cell = row.getCell(0);
        String cellValue = cell.getStringCellValue();

// Close the workbook and file streams
        workbook.close();
        fis.close();
    }
}