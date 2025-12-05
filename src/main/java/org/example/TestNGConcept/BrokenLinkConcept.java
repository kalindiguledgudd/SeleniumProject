//package org.example.TestNGConcept;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//import java.io.IOException;
//import java.net.HttpURLConnection;
//import java.net.URL;
//import java.net.URLConnection;
//import java.util.List;
//
//public class BrokenLinkConcept {
//    public static void main(String[] args) throws IOException {
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://www.hyrtutorials.com/p/frames-practice.html");
//        List<WebElement> links = (List<WebElement>) driver.findElements(By.tagName("a"));
//        for(WebElement link:links){
//            String linkUrl = link.getAttribute("href");
//            URL url = new URL(linkUrl);
//            URLConnection urlConnection = url.openConnection();
//            HttpURLConnection httpURLConnection = (HttpURLConnection) urlConnection;
//            httpURLConnection.connect();
//            httpURLConnection.setConnectTimeout(5000);
//            if(httpURLConnection.getResponseCode()==200){
//                System.out.println(linkUrl + " - " + httpURLConnection.getResponseCode() + " - " + httpURLConnection.getResponseMessage());
//            }
//            else {
//                System.err.println(linkUrl + " - " + httpURLConnection.getResponseCode() + " - " + httpURLConnection.getResponseMessage());
//            }
//            httpURLConnection.disconnect();
//        }
//        driver.quit();
//    }
//}
