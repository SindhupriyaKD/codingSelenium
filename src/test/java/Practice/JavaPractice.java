package Practice;

import org.apache.poi.ss.formula.atp.Switch;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.IOException;

public class JavaPractice
{
    @Test
    public void readFile() throws IOException
    {
        FileInputStream fis = new FileInputStream("src/test/resources/FileHandling.xlsx");
        XSSFWorkbook workbook=new XSSFWorkbook(fis);
        Sheet sheet=workbook.getSheet("FileHandling");
        int row=sheet.getPhysicalNumberOfRows();
        for (int i=0;i<row;i++)
        {
            Row sheetRow=sheet.getRow(i);
            int cell =sheetRow.getPhysicalNumberOfCells();
            for (int j=0;j<cell;j++)
            {
                Cell cell1=sheetRow.getCell(j);
                switch (cell1.getCellType())
                {
                    case STRING -> {
                        System.out.println(cell1.getStringCellValue()+" | ");
                        break;
                    }
                    case NUMERIC ->
                    {
                        System.out.println(cell1.getStringCellValue() + " | ");
                        break;
                    }
                    case BOOLEAN ->
                    {
                        System.out.println(cell1.getStringCellValue() + " | ");
                        break;
                    }
                    default -> System.out.println(" | ");
                }
            }
        }
        workbook.close();
        fis.close();
    }
}
