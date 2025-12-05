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
//public class BrokenImages {
//    public static void main(String[] args) throws IOException {
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://unsplash.com/");
//        List<WebElement> links = driver.findElements(By.tagName("img"));
//        String imgUrl = "";
//        try {
//            for (WebElement link : links) {
//                imgUrl = link.getAttribute("src");
//                URL url = new URL(imgUrl);
//                URLConnection urlConnection = url.openConnection();
//                HttpURLConnection httpURLConnection = (HttpURLConnection) urlConnection;
//                httpURLConnection.connect();
//                httpURLConnection.setConnectTimeout(5000);
//                if (httpURLConnection.getResponseCode() == 200) {
//                    System.out.println(imgUrl + " - " + httpURLConnection.getResponseCode());
//                } else {
//                    System.err.println(imgUrl + " - " + httpURLConnection.getResponseCode());
//                }
//                httpURLConnection.disconnect();
//            }
//        } catch (Exception e){
//            System.err.println(imgUrl);
//        }
//        driver.quit();
//    }
//}
