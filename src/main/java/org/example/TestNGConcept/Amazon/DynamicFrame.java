package org.example.TestNGConcept.Amazon;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DynamicFrame {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.google.com/recaptcha/api2/demo");


        WebElement element = driver.findElement(By.xpath("//iframe[contains(@title,'reCAPTCHA')]"));

        WebDriverWait wait = new WebDriverWait(driver,Duration.ofMillis(4000));

        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(element));

        WebElement element1 = wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.id("recaptcha-anchor"))));

        element1.click();

        Thread.sleep(2000);

        driver.switchTo().defaultContent();

        driver.findElement(By.id("recaptcha-demo-submit")).click();

        Thread.sleep(2000);

        driver.quit();

    }
}
