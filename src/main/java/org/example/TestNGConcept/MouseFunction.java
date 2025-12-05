package org.example.TestNGConcept;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.time.Duration;

public class MouseFunction {
    public static void main(String[] args) throws IOException, InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(5000));
        driver.get("https://www.globalsqa.com/demo-site/draganddrop/#google_vignette");
        driver.switchTo().frame(driver.findElement(By.className("demo-frame")));
        WebElement source = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@alt = 'The peaks of High Tatras']")));
        WebElement target = driver.findElement(By.id("trash"));
        Actions actions = new Actions(driver);
        Thread.sleep(2000);
        actions.dragAndDrop(source,target).perform();
        Thread.sleep(3000);
        driver.quit();
    }

}
