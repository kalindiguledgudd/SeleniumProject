//package org.example.TestNGConcept;
//
//import org.openqa.selenium.*;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//import java.time.Duration;
//
//public class JavascriptexecutorPractice {
//    public static void main(String[] args) throws InterruptedException {
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(2000));
//        driver.get("https://www.facebook.com/");
//        WebElement element = driver.findElement(By.xpath("//button[@class = '_42ft _4jy0 _6lth _4jy6 _4jy1 selected _51sy']"));
//        flash(element,driver);
//        drawBorder(element,driver);
//        generateAlert(driver,"Hello Cuties");
//        Alert alert = driver.switchTo().alert();
//        alert.accept();
//        Thread.sleep(3000);
//        String title = getTitle(driver);
//        System.out.println(title);
//        String innerText = getinnerText(driver);
//        System.out.println(innerText);
//        String email = getElement(driver);
//        System.out.println(email);
//        clickElement(element,driver);
//        driver.quit();
//    }
//
//    public static void flash(WebElement element, WebDriver driver){
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        String bgcolor = element.getCssValue("backgroundColor");
//        for(int i =0;i<10;i++){
//            changeColor("rgb(0,200,0)",driver,element);
//            changeColor(bgcolor,driver,element);
//        }
//
//    }
//
//    public static void changeColor(String color,WebDriver driver,WebElement element){
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        js.executeScript("arguments[0].style.backgroundColor = '"+color+"'", element);
//    }
//
//    public static void drawBorder(WebElement element,WebDriver driver){
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        js.executeScript("arguments[0].style.border = '3px solid red'",element);
//    }
//
//    public static void generateAlert(WebDriver driver, String message){
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        js.executeScript("alert('"+message+"')");
//    }
//
//    public static void clickElement(WebElement element,WebDriver driver){
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        js.executeScript("arguments[0].click();",element);
//    }
//
//    public static void refreshMethod(WebDriver driver){
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        js.executeScript("history.go(0)");
//    }
//
//    public static String getTitle(WebDriver driver){
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//       String title = js.executeScript("return document.title;").toString();
//       return  title;
//    }
//
//    public static String getinnerText(WebDriver driver){
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        String innerText = js.executeScript("return document.documentElement.innerText;").toString();
//        return  innerText;
//    }
//
//    public static String getElement(WebDriver driver){
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        js.executeScript("document.getElementById('email').value = 'kalindig484@gmail.com';");
//        WebElement element =driver.findElement(By.id("pass"));
//        js.executeScript("arguments[0].value = 'Kali@1996';",element);
//        String email = js.executeScript("return document.getElementById('email').value;").toString();
//        return  email;
//    }
//
//
//}
