//package org.example.TestNGConcept;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.Keys;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.interactions.Action;
//import org.openqa.selenium.interactions.Actions;
//
//import java.time.Duration;
//
//public class KeyBoardConcept {
//    public static void main(String[] args) throws InterruptedException {
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(2000));
//        driver.get("https://www.google.com/");
//        WebElement element = driver.findElement(By.name("q"));
//        System.out.println(element.isDisplayed());
//        System.out.println(element.getText());
//        System.out.println(element.isEnabled());
//        System.out.println(element.getLocation());
//        System.out.println(element.getTagName());
//        System.out.println(element.getSize());
//        //driver.findElement(By.name("q")).sendKeys("Selenium" + Keys.ENTER);
////        Actions action = new Actions(driver);
//////        Action element = action.keyDown(Keys.CONTROL).sendKeys("a").build();
//////        element.perform();
////        WebElement element = driver.findElement(By.name("q"));
////        action.keyDown(Keys.SHIFT).sendKeys(element,"s").keyUp(Keys.SHIFT).sendKeys("elenium").build().perform();
////        Thread.sleep(2000);
//        driver.quit();
//    }
//}
