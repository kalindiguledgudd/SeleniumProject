package org.example.TestNGConcept.Amazon;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.List;

import java.time.Duration;

public class DynamicWebTable {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(5000));
        driver.get("https://testautomationpractice.blogspot.com/");


        WebElement table = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table[@id ='taskTable']")));
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id ='taskTable']/tbody/tr"));

        for(WebElement row:rows){
        List<WebElement>  cells = row.findElements(By.tagName("td"));
        for(WebElement cell:cells) {
            System.out.println(cell.getText());
        }

        }
        driver.quit();
    }
}
