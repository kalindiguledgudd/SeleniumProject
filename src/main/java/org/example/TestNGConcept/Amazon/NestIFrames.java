package org.example.TestNGConcept.Amazon;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class NestIFrames {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(2000));

        driver.get("https://www.hyrtutorials.com/p/frames-practice.html");

        driver.switchTo().frame("frm3");
        driver.findElement(By.id("name")).sendKeys("Kalindi Guledgudd");

        Thread.sleep(2000);
        driver.switchTo().frame("frm1");

        WebElement element =driver.findElement(By.id("course"));

        Select select = new Select(element);

        select.selectByVisibleText("Java");

        Thread.sleep(2000);

        driver.switchTo().parentFrame();

        driver.switchTo().frame("frm2");
        driver.findElement(By.id("firstName")).sendKeys("Kamal Bind");
        Thread.sleep(2000);

        driver.switchTo().defaultContent();

        driver.switchTo().frame("frm1");

        WebElement element1 = driver.findElement(By.id("selectnav1"));
        Select select1 = new Select(element1);

        select1.selectByVisibleText("-- Selenium");

        Thread.sleep(2000);

        driver.switchTo().defaultContent();
        driver.findElement(By.id("name")).clear();
        Thread.sleep(2000);
        driver.findElement(By.id("name")).sendKeys("Kalindi Panchal");

        Thread.sleep(2000);



        driver.quit();



    }

    }
