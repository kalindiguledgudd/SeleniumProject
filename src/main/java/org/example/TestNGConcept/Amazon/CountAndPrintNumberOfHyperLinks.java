package org.example.TestNGConcept.Amazon;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class CountAndPrintNumberOfHyperLinks {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(2000));

        driver.get("https://www.calculator.net/");

        List<WebElement> elements = driver.findElements(By.tagName("a"));
        System.out.println("Total links on wepage:" +elements.size());

        for(WebElement element:elements) {
            System.out.println(element.getText());
        }

        driver.quit();
    }
}
