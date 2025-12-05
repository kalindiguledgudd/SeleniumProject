//package org.example.TestNGConcept;
//
//import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
//import org.apache.poi.ss.usermodel.DataFormatter;
//import org.apache.poi.xssf.usermodel.XSSFRow;
//import org.apache.poi.xssf.usermodel.XSSFSheet;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//
//import java.io.File;
//import java.io.IOException;
//import java.util.Arrays;
//
//public class DataSupplier {
//    public void ds() throws IOException, InvalidFormatException {
//        File file = new File("C:\\Users\\anush\\IdeaProjects\\SeleniumPractices\\ExcelFiles\\Employee data.xlsx");
//        XSSFWorkbook workbook = new XSSFWorkbook(file);
//        XSSFSheet sheet = workbook.getSheetAt(0);
//        int rowCount = sheet.getPhysicalNumberOfRows();
//        Object[][] data = null;
//        for (int i = 0; i < rowCount; i++) {
//            XSSFRow row = sheet.getRow(i);
//            int cellCount = row.getLastCellNum();
//            data = new Object[rowCount][cellCount];
//            DataFormatter df = new DataFormatter();
//            for (int j = 0; j < cellCount; j++) {
//                data[i][j] = df.formatCellValue(sheet.getRow(i).getCell(j));
//            }
//        }
//        for (Object[] o : data) {
//            System.out.println(Arrays.toString(o));
//        }
//    }
//}