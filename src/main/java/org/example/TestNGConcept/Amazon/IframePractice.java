package org.example.TestNGConcept.Amazon;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class IframePractice {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(3000));

        driver.get("https://mail.rediff.com/cgi-bin/login.cgi?utm_source=chatgpt.com");

        driver.switchTo().frame("rv-h5-e5c711ae52");


        driver.findElement(By.id("firstname")).sendKeys("Kalindi Guledgudd");

        Thread.sleep(4000);

        driver.quit();
    }
}
