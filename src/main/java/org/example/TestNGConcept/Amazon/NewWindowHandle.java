package org.example.TestNGConcept.Amazon;

import com.aventstack.extentreports.gherkin.model.ScenarioOutline;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class NewWindowHandle {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(5000));
        driver.get("https://www.google.com/?zx=1756983332374&no_sw_cr=1");
        String parentWindowHandle = driver.getWindowHandle();
        System.out.println("Title: " +driver.getTitle());

        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.instagram.com/");
        System.out.println("Title: " +driver.getTitle());

        driver.close();

        driver.switchTo().window(parentWindowHandle);
        System.out.println("Title: " +driver.getTitle());

        driver.quit();

    }

    }
