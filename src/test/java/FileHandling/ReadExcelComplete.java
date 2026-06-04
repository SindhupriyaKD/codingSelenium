package FileHandling;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;

//        | Name  | Age | City |
//        | ----- | --- | ---- |
//        | John  | 25  | NY   |
//        | Alice | 30  | LA   |


public class ReadExcelComplete {

    public static void main(String[] args) {

        String filePath = "testdata.xlsx";

        try {
            FileInputStream file = new FileInputStream(filePath);

            Workbook workbook = new XSSFWorkbook(file);
            Sheet sheet = workbook.getSheet("Sheet1");

            int rows = sheet.getPhysicalNumberOfRows();

            for (int i = 0; i < rows; i++) {

                Row row = sheet.getRow(i);

                int cols = row.getPhysicalNumberOfCells();

                for (int j = 0; j < cols; j++) {

                    Cell cell = row.getCell(j);

                    switch (cell.getCellType()) {

                        case STRING:
                            System.out.print(cell.getStringCellValue() + " | ");
                            break;

                        case NUMERIC:
                            System.out.print(cell.getNumericCellValue() + " | ");
                            break;

                        case BOOLEAN:
                            System.out.print(cell.getBooleanCellValue() + " | ");
                            break;

                        default:
                            System.out.print(" | ");
                    }
                }

                System.out.println();
            }

            workbook.close();
            file.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}