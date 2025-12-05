package org.example.TestNGConcept.Amazon;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class PaginationWebTable {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // primary wait (5s) and longer wait when waiting for rows (10s)
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        try {
            driver.get("https://testautomationpractice.blogspot.com/");

            // pagination anchors locator (adapt if your markup differs)
            String pagesXpath = "//ul[@class='pagination']//a"; // all page anchors

            // find how many numeric page links are visible initially
            List<WebElement> pageAnchors = driver.findElements(By.xpath(pagesXpath));
            int totalPages = 0;
            for (WebElement a : pageAnchors) {
                String t = a.getText().trim();
                if (t.matches("\\d+")) totalPages++;
            }
            if (totalPages == 0) totalPages = 1; // fallback

            // table rows xpath (uses BookTable as on the test page)
            String rowsXpath = "//table[@id" +
                    "='productTable']/tbody/tr";

            for (int p = 1; p <= totalPages; p++) {
                // click page link by visible page number (re-find each time)
                String pageLinkXpath = String.format("//ul[@class='pagination']//a[normalize-space()='%d']", p);
                WebElement pageLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(pageLinkXpath)));
                pageLink.click();

                // wait until at least one row appears (longer wait)
                WebDriverWait longWait = new WebDriverWait(driver, Duration.ofSeconds(10));
                longWait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath(rowsXpath), 0));

                // re-find rows for this page
                List<WebElement> rows = driver.findElements(By.xpath(rowsXpath));

                // determine column count correctly: header (<th>) or data (<td>)
                int columnsCount = 0;
                if (!rows.isEmpty()) {
                    List<WebElement> headerThs = rows.get(0).findElements(By.tagName("th"));
                    if (!headerThs.isEmpty()) {
                        columnsCount = headerThs.size();
                    } else {
                        // If first row is already a data row (no header), use its td count
                        List<WebElement> firstRowTds = rows.get(0).findElements(By.tagName("td"));
                        columnsCount = firstRowTds.size();
                    }
                }

                System.out.println("=== Page " + p + " | rows: " + rows.size() + " | cols: " + columnsCount + " ===");

                // iterate rows: start from 2 to skip header row (header is tr[1] on that page)
                // note: rows.size() is number of tr elements in tbody (including header)
                for (int r = 2; r <= rows.size(); r++) {
                    StringBuilder sb = new StringBuilder();
                    for (int c = 1; c <= columnsCount; c++) {
                        String cellXpath = "//table[@id='productTable']/tbody/tr[" + r + "]/td[" + c + "]";
                        String data = "";
                        try {
                            data = driver.findElement(By.xpath(cellXpath)).getText().trim();
                        } catch (Exception e) {
                            // if any cell not found, keep data empty — continue gracefully
                        }
                        if (c > 1) sb.append(" | ");
                        sb.append(data);
                    }
                    System.out.println(sb.toString());
                }
            }

        } finally {
            driver.quit();
        }
    }
}