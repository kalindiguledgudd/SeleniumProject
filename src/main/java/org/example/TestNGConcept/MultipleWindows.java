package org.example.TestNGConcept;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;
import java.util.List;
import java.util.Set;

public class MultipleWindows {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", List.of("disable-popup-blocking"));
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(2000));
        driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");

        java.lang.String parentHandle = driver.getWindowHandle();
        JavascriptExecutor javascriptExecutor = (JavascriptExecutor) driver;
        WebElement element = driver.findElement(By.id("newWindowBtn"));
        javascriptExecutor.executeScript("window.scrollTo(arguments[0],arguments[1])",element.getLocation().getX(),element.getLocation().getY());
        Thread.sleep(3000);
        driver.findElement(By.id("newWindowBtn")).click();
        Set<java.lang.String> handles = driver.getWindowHandles();
        for(java.lang.String handle:handles){
            if(!handle.equals(parentHandle)){
                driver.switchTo().window(handle);
                Thread.sleep(2000);
                driver.findElement(By.id("firstName")).sendKeys("Kalindi");
                Thread.sleep(2000);
                driver.close();
            }

            driver.switchTo().window((parentHandle));
            WebElement element1 = driver.findElement(By.id("name"));
            javascriptExecutor.executeScript("window.scrollTo(arguments[0],arguments[1])",element1.getLocation().getX(),element1.getLocation().getY());
            Thread.sleep(2000);
            driver.findElement(By.id("name")).sendKeys("Guledgudd");

        }
        driver.quit();
    }
}
