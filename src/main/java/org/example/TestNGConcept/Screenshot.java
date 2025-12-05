package org.example.TestNGConcept;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.FileOutputStream;

import java.io.IOException;

public class Screenshot {
    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.w3schools.com/");
        WebElement element = driver.findElement(By.xpath("//span[text() = 'Sign In']"));
        TakesScreenshot ts = (TakesScreenshot) driver;
        File file = ts.getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(file,new File("C:\\Users\\anush\\OneDrive\\Pictures\\Screenshots\\img.png"));

        File file1 = element.getScreenshotAs(OutputType.FILE);
        String newFile = "C:\\Users\\anush\\OneDrive\\Pictures\\Screenshots\\element.png";
        FileUtils.copyFile(file1, new File(newFile));

//        String base64Code = ts.getScreenshotAs(OutputType.BASE64);
//        byte[] byteArray = Base64.getDecoder().decode(base64Code);
//        File file = new File("C:\\Users\\anush\\OneDrive\\Pictures\\Screenshots\\img1.png");
//        FileOutputStream fileOutputStream = new FileOutputStream(file);
//        fileOutputStream.write(byteArray);
//        fileOutputStream.close();
//
//            byte[] bytes = ts.getScreenshotAs(OutputType.BYTES);
//        File file = new File("C:\\Users\\anush\\OneDrive\\Pictures\\Screenshots\\img1.png");
//        FileOutputStream fileOutputStream = new FileOutputStream(file);
//        fileOutputStream.write(bytes);
//        fileOutputStream.close();
        driver.quit();
    }
}
