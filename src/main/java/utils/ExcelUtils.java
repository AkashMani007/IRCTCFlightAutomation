package utils;

import org.apache.poi.xssf.usermodel.*;
import java.io.FileInputStream;

public class ExcelUtils {

    public static String getData(int row, int col) {

        try {
            FileInputStream file = new FileInputStream("src/test/resources/testdata.xlsx");
            XSSFWorkbook wb = new XSSFWorkbook(file);
            return wb.getSheet("Sheet1").getRow(row).getCell(col).getStringCellValue();

        } catch (Exception e) {
            return "";
        }
    }
}
