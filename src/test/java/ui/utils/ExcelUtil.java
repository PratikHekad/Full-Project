package ui.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;

public class ExcelUtil {

    private static final String FILE_PATH = "src/test/resources/testdata.xlsx";
    private static final String SHEET_NAME = "Sheet1";

    public static String getData(int row, int col) {

        try (FileInputStream fis = new FileInputStream(FILE_PATH);
                Workbook wb = new XSSFWorkbook(fis)) {

            Sheet sheet = wb.getSheet(SHEET_NAME);

            if (sheet == null) {
                throw new RuntimeException("Sheet not found: " + SHEET_NAME);
            }

            Row r = sheet.getRow(row);
            if (r == null)
                return "";

            Cell cell = r.getCell(col);
            if (cell == null)
                return "";

            // Handle different data types safely
            switch (cell.getCellType()) {
                case STRING:
                    return cell.getStringCellValue();

                case NUMERIC:
                    return String.valueOf((int) cell.getNumericCellValue());

                case BOOLEAN:
                    return String.valueOf(cell.getBooleanCellValue());

                default:
                    return "";
            }

        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}