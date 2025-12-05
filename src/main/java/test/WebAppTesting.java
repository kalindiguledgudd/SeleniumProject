//package test;
//
//import com.aventstack.extentreports.ExtentTest;
//import com.aventstack.extentreports.Status;
//import io.appium.java_client.android.AndroidDriver;
//import org.openqa.selenium.Keys;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.remote.DesiredCapabilities;
//import org.openqa.selenium.By;
//
//import java.net.URL;
//
//public class WebAppTesting extends ExtentReportDemo {
//    public static void main(String[] args) throws Exception {
//        ExtentTest test = extent.createTest("ChromeTesting","This is WebAppTesting");
//        DesiredCapabilities dc = new DesiredCapabilities();
//        dc.setCapability("automationName", "UiAutomator2");
//        dc.setCapability("platformName", "Android");
//        dc.setCapability("platformVersion", "15");   // change to your real device version
//        dc.setCapability("deviceName", "Android");
//        dc.setCapability("browserName", "Chrome");
//        dc.setCapability("chromedriverExecutable", "C:\\Users\\anush\\IdeaProjects\\SeleniumPractices\\src\\main\\java\\driver\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
//
//        URL url = new URL("http://0.0.0.0:4723/wd/hub");
//        AndroidDriver driver = new AndroidDriver(url, dc);
//        test.log(Status.INFO,"ChromeTesting has Started");
//
//        // Open Google
//        driver.get("https://www.google.com/");
//        test.log(Status.PASS,"url opened");
//        Thread.sleep(3000);
//
//        // Locate search box using By.name
//
//        WebElement searchBox = driver.findElement(By.name("q"));
//        searchBox.sendKeys("Difference between selenium and Appium");
//        test.log(Status.PASS,"Search data entered");
//        Thread.sleep(2000);
//        searchBox.sendKeys(Keys.ENTER);
//        test.log(Status.PASS,"Key pressed and data submitted successfully");
//
//        driver.quit();
//    }
//}
