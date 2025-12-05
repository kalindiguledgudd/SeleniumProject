//package org.example.TestNGConcept;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//import java.io.IOException;
//
//public class ScrollFunctions {
//    public static void main(String[] args) throws IOException, InterruptedException {
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://www.w3schools.com/");
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        //js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
//        WebElement element = driver.findElement(By.xpath("//a[contains(text(),'Learn How To')]"));
//        //js.executeScript("window.scrollTo(arguments[0],arguments[1])",element.getLocation().getX(),element.getLocation().getY());
//        js.executeScript("arguments[0].scrollIntoView",element);
//        Thread.sleep(2000);
//        element.click();
//        Thread.sleep(2000);
//        driver.quit();
//    }
//}
