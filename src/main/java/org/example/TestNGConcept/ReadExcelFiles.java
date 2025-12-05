package org.example.TestNGConcept;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class ReadExcelFiles {
    public static void main(String[] args) throws IOException {
        File file = new File("C:\\Users\\anush\\IdeaProjects\\SeleniumPractices\\ExcelFiles\\Employee data.xlsx");
        FileInputStream fis = new FileInputStream(file);
        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        XSSFSheet sheet = workbook.getSheetAt(0);

        int rowCount = sheet.getPhysicalNumberOfRows();
        for(int i =0; i< rowCount;i++){
            XSSFRow row = sheet.getRow(i);

            int cellCount = row.getPhysicalNumberOfCells();
            for(int j=0;j< cellCount;j++){
                XSSFCell cell = row.getCell(j);
                String cellValue = getCellValue(cell);
                System.out.print("||" +cellValue);
            }
            System.out.println();
        }




    }

    public static String getCellValue(XSSFCell cell){
        switch (cell.getCellType()){
            case NUMERIC:
                return String.valueOf(cell.getNumericCellValue());

            case STRING:
                return cell.getStringCellValue();

            default:
                return cell.getStringCellValue();
        }

    }
}
