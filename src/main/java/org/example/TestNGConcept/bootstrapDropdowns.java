//package org.example.TestNGConcept;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//import java.util.List;
//
//
//public class bootstrapDropdowns {
//    public static void main(String[] args) throws InterruptedException {
//        WebDriver driver = new ChromeDriver();
//
//        driver.manage().window().maximize();
//        driver.get("https://www.jquery-az.com/boots/demo.php?ex=63.0_2");
//        WebElement button = driver.findElement(By.xpath("/html/body/div[3]/table/tbody/tr[2]/td[3]/div/span/div/button"));
//        button.click();
//        List<WebElement> elements = driver.findElements(By.xpath("//ul[@class='multiselect-container dropdown-menu']/li[not(@class='multiselect-item multiselect-group')]"));
//        for(WebElement element : elements){
//            String name = (element.getText());
//            if(name.equals("jQuery")){
//                element.click();
//                Thread.sleep(2000);
//            }
//
//            if(name.equals("CSS") && driver.findElement(By.xpath("//ul[@class='multiselect-container dropdown-menu']/li[not(@class='multiselect-item multiselect-group')]/a/label/input[@value='CSS']")).isEnabled() ){
//                element.click();
//                Thread.sleep(2000);
//            }
//
//        }
//
//        driver.quit();
//
//    }
//
//}
