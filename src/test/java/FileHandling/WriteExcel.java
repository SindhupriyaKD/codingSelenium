package FileHandling;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class WriteExcel {

    public static void main(String[] args) {

        String path = "src/test/resources/testdata.xlsx";

        try (Workbook workbook = new XSSFWorkbook();
             FileOutputStream fileOut = new FileOutputStream(path)) {

            Sheet sheet = workbook.createSheet("Sheet1");

            // Header row
            Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("Name");
            header.createCell(1).setCellValue("Age");
            header.createCell(2).setCellValue("City");

            // Data row 1
            Row row1 = sheet.createRow(1);
            row1.createCell(0).setCellValue("John");
            row1.createCell(1).setCellValue(25);
            row1.createCell(2).setCellValue("NY");

            // Data row 2
            Row row2 = sheet.createRow(2);
            row2.createCell(0).setCellValue("Alice");
            row2.createCell(1).setCellValue(30);
            row2.createCell(2).setCellValue("LA");

            workbook.write(fileOut);

            System.out.println("Excel file written successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static void writecompleteexcel(String[] args) throws Exception {

        String path = "src/test/resources/testdata.xlsx";

        FileInputStream fis = new FileInputStream(path);
        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheet("Sheet1");

        int lastRow = sheet.getLastRowNum();

        Row newRow = sheet.createRow(lastRow + 1);
        newRow.createCell(0).setCellValue("Bob");
        newRow.createCell(1).setCellValue(28);
        newRow.createCell(2).setCellValue("Chicago");

        fis.close();

        FileOutputStream fos = new FileOutputStream(path);
        workbook.write(fos);

        workbook.close();
        fos.close();

        System.out.println("Data appended successfully!");
    }
}