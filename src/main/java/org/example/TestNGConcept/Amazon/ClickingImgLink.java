package org.example.TestNGConcept.Amazon;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ClickingImgLink {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(3000));

        driver.get("https://blinkit.com/cn/milk/cid/14/922?utm_source=google&utm_medium=cpc&utm_campaign=21439030315&utm_content=169426454132&utm_term=blinkit&gad_source=1&gad_campaignid=21439030315&gbraid=0AAAAADfkql5E56c5BBOZWdgXC2E8HlPsf&gclid=Cj0KCQjwzt_FBhCEARIsAJGFWVkYltlPBnsR69AI0-5HGoy83iv5Wpr8F_kmoQnvq0HBU4CaBVJMVYsaAiqyEALw_wcB");

        WebDriverWait wait = new WebDriverWait(driver,Duration.ofMillis(2000));
        WebElement img = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
                "//img[contains(@src,'5734b087-3ad9-485f-bbe2-52079cd9e35d')]"
                )));

        img.click();
        Thread.sleep(5000);

        driver.quit();
    }
}
