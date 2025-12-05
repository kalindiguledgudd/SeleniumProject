package org.example.TestNGConcept.Amazon;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class DropDownPractice {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(2000));

        driver.get("https://www.globalsqa.com/demo-site/select-dropdown-menu/");
        WebElement element = driver.findElement(By.tagName("select"));


        Select select = new Select(element);

        Thread.sleep(2000);
        select.selectByValue("DZA");
        Thread.sleep(2000);

        List<WebElement> listOfAllElements = select.getOptions();
        System.out.println("List Of All The Elements");
        for(WebElement element1: listOfAllElements) {
            System.out.println(element1.getText());
        }

    }
}
