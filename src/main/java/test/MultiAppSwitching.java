//package test;
//
//import io.appium.java_client.android.AndroidDriver;
//import org.openqa.selenium.remote.DesiredCapabilities;
//import org.testng.annotations.AfterTest;
//import org.testng.annotations.BeforeTest;
//import org.testng.annotations.Test;
//
//import java.net.MalformedURLException;
//import java.net.URL;
//
//public class MultiAppSwitching {
//        public static AndroidDriver driver;
//
//        @BeforeTest
//        public void setUp() throws MalformedURLException {
//            DesiredCapabilities cap1 = new DesiredCapabilities();
//            cap1.setCapability("platformName", "Android");
//            cap1.setCapability("deviceName", "motorola g45 5G");
//            cap1.setCapability("platformVersion", "15");
//            cap1.setCapability("automationName", "UiAutomator2");
//            cap1.setCapability("appPackage", "com.google.android.youtube");
//            cap1.setCapability("appActivity", "com.google.android.youtube.HomeActivity");
//
//            AndroidDriver driver = new AndroidDriver(
//                    new URL("http://0.0.0.0:4723/wd/hub"), cap1
//            );
//
//        }
//
//        @Test
//        public void switchBetweenApps() throws InterruptedException {
//            System.out.println("YouTube launched");
//            Thread.sleep(4000);
//
//            driver.activateApp("com.google.android.gm");
//            System.out.println("Switched to Gmail");
//            Thread.sleep(4000);
//
//            driver.terminateApp("com.google.android.gm");
//            System.out.println("Terminated Gmail");
//            Thread.sleep(2000);
//
//            driver.activateApp("com.google.android.youtube");
//            System.out.println("Back to YouTube");
//            Thread.sleep(4000);
//
//            driver.terminateApp("com.google.android.youtube");
//            driver.terminateApp("com.google.android.youtube");
//            System.out.println("Terminated YouTube");
//        }
//
//        @AfterTest
//    public void tearDown() {
//            if(driver!=null) {
//                driver.quit();
//            }
//
//        }
//
//
//
//    }
//
//
