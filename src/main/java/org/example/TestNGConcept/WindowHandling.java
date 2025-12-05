//package org.example.TestNGConcept;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//import java.util.Set;
//
//public class WindowHandling {
//    public static void main(String[] args) throws InterruptedException {
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://demo.automationtesting.in/Windows.html");
//        String parentHandle = driver.getWindowHandle();
//        driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[2]/a")).click();
//        driver.findElement(By.xpath("//button[text()='click']")).click();
//        Set<String> handles = driver.getWindowHandles();
//        for(String handle: handles){
//            if(!handle.equals(parentHandle)){
//                driver.switchTo().window(handle);
//                driver.manage().window().maximize();
//                Thread.sleep(5000);
//                JavascriptExecutor js = (JavascriptExecutor) driver;
//                WebElement element =driver.findElement(By.xpath("//a[@class = 'border-0']/img[@title = 'BrowserStack']"));
//                js.executeScript("arguments[0].scrollIntoView();", element);
//
//                Thread.sleep(4000);
//                driver.close();
//
//
//            }
//
//            driver.switchTo().window(parentHandle);
//            Thread.sleep(2000);
//
//        }
//
//        driver.quit();
//    }
//
//}
