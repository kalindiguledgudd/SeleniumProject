//package org.example.TestNGConcept;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//
//import java.util.Arrays;
//
//public class NavigationMethods {
//    public static void main(String[] args) throws InterruptedException {
//        ChromeOptions options = new ChromeOptions();
//        options.setExperimentalOption("excludeSwitches", Arrays.asList("disable-popup-blocking"));
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://www.google.com");
//        driver.findElement(By.xpath("//*[@id=\"APjFqb\"]")).sendKeys("w3Keys");
//        driver.findElement(By.xpath("/html/body/div[1]/div[3]/form/div[1]/div[1]/div[3]/center/input[1]")).submit();
//        Thread.sleep(3000);
//        driver.navigate().to("https://www.facebook.com/");
//        driver.findElement(By.id("email")).sendKeys("abc@gmail.com");
//        Thread.sleep(3000);
//        driver.navigate().refresh();
//        Thread.sleep(3000);
//        driver.navigate().back();
//        Thread.sleep(3000);
//        driver.navigate().forward();
//        Thread.sleep(2000);
//        driver.quit();
//    }
//}
