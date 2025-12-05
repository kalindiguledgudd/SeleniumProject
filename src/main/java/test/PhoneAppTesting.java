//package test;
//
//import io.appium.java_client.android.AndroidDriver;
//import io.appium.java_client.remote.MobileCapabilityType;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.remote.DesiredCapabilities;
//
//import java.net.MalformedURLException;
//import java.net.URL;
//
//public class PhoneAppTesting {
//    public static void main(String[] args) throws MalformedURLException, InterruptedException {
//        DesiredCapabilities dc = new DesiredCapabilities();
//        dc.setCapability(MobileCapabilityType.AUTOMATION_NAME, "Appium");
//        dc.setCapability(MobileCapabilityType.PLATFORM_NAME, "Android");
//        dc.setCapability(MobileCapabilityType.PLATFORM_VERSION, "15");
//        dc.setCapability(MobileCapabilityType.DEVICE_NAME, "Android");
//        dc.setCapability("appPackage", "com.google.android.dialer");
//        dc.setCapability("appActivity", "com.google.android.dialer.extensions.GoogleDialtactsActivity");
//
//        URL url = new URL("http://192.168.29.49:4723/wd/hub");
//        AndroidDriver<WebElement> driver = new AndroidDriver<WebElement>(url, dc);
//
//        Thread.sleep(2000);
//
//        driver.findElementById("com.google.android.dialer:id/dialpad_fab").click();
//        Thread.sleep(2000);
//
//        driver.findElementById("com.google.android.dialer:id/nine").click();
//        driver.findElementById("com.google.android.dialer:id/seven").click();
//        driver.findElementById("com.google.android.dialer:id/four").click();
//        driver.findElementById("com.google.android.dialer:id/two").click();
//        driver.findElementById("com.google.android.dialer:id/four").click();
//        driver.findElementById("com.google.android.dialer:id/five").click();
//        driver.findElementById("com.google.android.dialer:id/zero").click();
//        driver.findElementById("com.google.android.dialer:id/eight").click();
//        driver.findElementById("com.google.android.dialer:id/zero").click();
//        driver.findElementById("com.google.android.dialer:id/five").click();
//
//        driver.findElementById("com.google.android.dialer:id/dialpad_voice_call_button").click();
//
//        Thread.sleep(4000);
//
//        driver.findElementById("com.google.android.dialer:id/incall_end_call").click();
//
//
//
//
//        driver.quit();
//
//    }
//}
