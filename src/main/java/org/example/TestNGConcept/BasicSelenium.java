//package org.example.TestNGConcept;
//
//
//import org.openqa.selenium.*;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.locators.RelativeLocator;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import java.io.IOException;
//import java.time.Duration;
//import java.util.List;
//import java.util.Objects;
//
//public class BasicSelenium {
//        public void practice() throws InterruptedException, IOException,NullPointerException {
//                WebDriver driver = new ChromeDriver();
//                driver.manage().window().maximize();
//                driver.manage().timeouts().implicitlyWait(Duration.ofMillis(2000));
//                WebDriverWait wait = new WebDriverWait(driver,Duration.ofMillis(5000));
////                driver.get("https://www.ebay.com/shop/half-price-used-books?_nkw=half+price+used+books");
////                //driver.findElement(By.xpath("//input[@name = 'messageSearchField']")).sendKeys("Hello");
////                //get the total count of links on the page
////                //get the links of each link
////                List<WebElement> linkList = driver.findElements(By.tagName("a"));
////                System.out.println(linkList.size());
////                for (WebElement webElement : linkList) {
////                        webElement.getText();
////                }
//
////                driver.get("https://www.hyrtutorials.com/p/basic-controls.html");
////                JavascriptExecutor js = (JavascriptExecutor) driver;
////                List<WebElement> checkboxes = (List<WebElement>) js.executeScript("document.getElementsByClassName('bcCheckBox')");
////                for(WebElement checkbox: Objects.requireNonNull(checkboxes)){
////                        checkbox.click();
////                        Thread.sleep(2000);
////                }
//
//                driver.get("https://www.google.com/");
//
//
//                driver.quit();
//        }
//}
//
