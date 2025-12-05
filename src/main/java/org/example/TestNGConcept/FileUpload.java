//package org.example.TestNGConcept;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//public class FileUpload {
//    public static void main(String[] args) throws InterruptedException {
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://omayo.blogspot.com/");
//        String projectPath = System.getProperty("user.dir");
//        //driver.findElement(By.id("uploadfile")).sendKeys("C:\\Users\\anush\\Downloads\\kalindi_Guledgudd.docx");
//        driver.findElement(By.id("uploadfile")).sendKeys(projectPath+"\\Files\\kalindi_Guledgudd.docx");
//        Thread.sleep(5000);
//        driver.quit();
//    }
//}
