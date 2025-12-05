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
//public class CalculatorAppTesting {
//    public static void main(String[] args) throws MalformedURLException, InterruptedException {
//        DesiredCapabilities dc = new DesiredCapabilities();
//        dc.setCapability(MobileCapabilityType.AUTOMATION_NAME, "Appium");
//        dc.setCapability(MobileCapabilityType.PLATFORM_NAME, "Android");
//        dc.setCapability(MobileCapabilityType.PLATFORM_VERSION, "15");
//        dc.setCapability(MobileCapabilityType.DEVICE_NAME, "Android");
//        dc.setCapability("appPackage","com.google.android.calculator");
//        dc.setCapability("appActivity","com.android.calculator2.Calculator");
//
//        URL url = new URL("http://192.168.29.49:4723/wd/hub");
//        AndroidDriver<WebElement> driver = new AndroidDriver<WebElement>(url, dc);
//
//        Thread.sleep(3000);
//
//        driver.findElementById("com.google.android.calculator:id/digit_7").click();
//        driver.findElementById("com.google.android.calculator:id/op_mul").click();
//        driver.findElementById("com.google.android.calculator:id/digit_3").click();
//        driver.findElementById("com.google.android.calculator:id/eq").click();
//
//        Thread.sleep(5000);
//
//        String value = driver.findElementById("com.google.android.calculator:id/formula").getText();
//
//        if(value.equals("21")) {
//            System.out.println("Test Passed");
//        }
//        else {
//            System.out.println("Test failed");
//        }
//
//        driver.quit();
//
//    }
//}
