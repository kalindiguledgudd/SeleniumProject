//package Pages;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//
//public class GoogleSearchPageTest {
//    static WebDriver driver = null;
//    public static void main(String[] args){
//        googleSearchTest();
//    }
//
//    public static void googleSearchTest(){
//        driver = new ChromeDriver();
//        GoogleSearchPage googleSearchPageObj = new GoogleSearchPage(driver);
//        driver.get("https://www.google.com/");
//        googleSearchPageObj.setTextInSearchBox("Hello Google");
//        googleSearchPageObj.clickSearchButton();
//
//        driver.quit();
//
//
//
//    }
//}
