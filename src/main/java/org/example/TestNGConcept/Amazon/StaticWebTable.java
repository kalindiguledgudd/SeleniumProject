package org.example.TestNGConcept.Amazon;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class StaticWebTable {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(5000));
        driver.get("https://testautomationpractice.blogspot.com/");
        List<WebElement> rows = driver.findElements(By.xpath("//table[@name='BookTable']//tbody/tr"));
        List<WebElement> columns = driver.findElements(By.xpath("//table[@name='BookTable']//tbody/tr[1]/th"));

        int rowSize = rows.size();
        int columnSize = columns.size();

        for(int r = 2; r<= rowSize; r++) {
            for(int c=1;c<=columnSize;c++) {
                String data = driver.findElement(By.xpath("//table[@name='BookTable']//tbody//tr["+ r +"]//td["+ c +"]")).getText();
                System.out.println(data);
            }
        }

        driver.quit();
    }
}

