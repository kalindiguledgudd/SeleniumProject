//package org.example.TestNGConcept;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//import java.time.Duration;
//import java.util.List;
//
//public class WebTableConcept {
//    public static void main(String[] args) {
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(2000));
//        //driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");
//        driver.get("https://www.kapruka.com/online/samedaydelivery");
//        List<WebElement> tr = driver.findElements(By.xpath("//table//tr"));
//        List<WebElement> cells =tr.get(1).findElements(By.tagName("td"));
//        //System.out.println(cells.get(5).getText());
//        for(WebElement cell: cells){
//            System.out.println(cell.getText());
//        }
//
//        driver.quit();
//    }
//}
