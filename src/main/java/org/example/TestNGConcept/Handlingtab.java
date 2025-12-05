//package org.example.TestNGConcept;
//
//import org.openqa.selenium.*;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import java.time.Duration;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Set;
//
//public class Handlingtab {
//    public static void main(String[] args) throws InterruptedException {
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        List<String> list = new ArrayList<>();
//        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(2000));
//        driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");
////        WebDriverWait wait = new WebDriverWait(driver,Duration.ofMillis(2000));
////        wait.until(ExpectedConditions.elementToBeClickable(By.id("newTabBtn")));
//        JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
//       WebElement element =  driver.findElement(By.id("newTabBtn"));
//        jsExecutor.executeScript("arguments[0].click;",element);
//
//
////        list.add(driver.getWindowHandle());
////        driver.switchTo().newWindow(WindowType.TAB);
////        driver.get("https://www.hyrtutorials.com/p/alertsdemo.html");
////        list.add(driver.getWindowHandle());
////        driver.switchTo().newWindow(WindowType.TAB);
////        driver.get("https://www.hyrtutorials.com/p/basic-controls.html");
////        list.add(driver.getWindowHandle());
////        System.out.println(driver.getTitle());
////        driver.close();
////        driver.switchTo().window(list.get(1));
////        System.out.println(driver.getTitle());
////        driver.close();
////        driver.switchTo().window(list.get(0));
////        System.out.println(driver.getTitle());
//        Set<String> handles = driver.getWindowHandles();
//        for(String handle: handles){
//            String currentPageTitle = driver.switchTo().window(handle).getTitle();
//            if(currentPageTitle.equals("AlertsDemo - H Y R Tutorials")) {
//                driver.findElement(By.id("alertBox"));
//                Alert alert = driver.switchTo().alert();
//                alert.accept();
//                break;
//            }
//        }
//        driver.quit();
//    }
//}
