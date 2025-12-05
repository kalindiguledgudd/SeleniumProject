//package Base;
//
//import io.appium.java_client.android.AndroidDriver;
//import org.openqa.selenium.remote.DesiredCapabilities;
//import org.testng.annotations.AfterTest;
//import org.testng.annotations.BeforeTest;
//
//import java.net.MalformedURLException;
//import java.net.URL;
//
//public class BaseClass {
//
//    public static AndroidDriver driver;
//
//    @BeforeTest
//    public void setUp() throws MalformedURLException, InterruptedException {
//        DesiredCapabilities caps = new DesiredCapabilities();
//        caps.setCapability("platformName", "Android");
//        caps.setCapability("deviceName", "motorola g45 5G");
//        caps.setCapability("platformVersion", "15");
//        caps.setCapability("automationName", "UiAutomator2");
//        caps.setCapability("appPackage", "com.google.android.youtube");
//        caps.setCapability("appActivity", "com.google.android.youtube.HomeActivity");
//
//        driver = new AndroidDriver(
//                new URL("http://0.0.0.0:4723/wd/hub"), caps
//        );
//
//        Thread.sleep(2000);
//    }
//
//    @AfterTest
//    public void tearDown() {
//        if (driver != null) {
//            driver.quit();
//        }
//    }
//}
