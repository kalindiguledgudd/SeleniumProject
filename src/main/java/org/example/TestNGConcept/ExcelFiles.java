package org.example.TestNGConcept;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import java.io.File;
import java.io.IOException;

public class ExcelFiles {
    public static void main(String[] args) throws IOException {

        HSSFWorkbook workbook = new HSSFWorkbook();
        HSSFSheet sheet = workbook.createSheet("test");
        sheet.createRow(0);
        sheet.getRow(0).createCell(0).setCellValue("kalindig484@gmail.com");
        sheet.getRow(0).createCell(1).setCellValue("Kali@1996");
        sheet.createRow(1);
        sheet.getRow(1).createCell(0).setCellValue("kamal.bind@gmail.com");
        sheet.getRow(1).createCell(1).setCellValue("Kamal@1996");


        File file = new File("C:\\Users\\anush\\IdeaProjects\\SeleniumPractices\\ExcelFiles\\test.xls");
        workbook.write(file);
        workbook.close();
    }
}
