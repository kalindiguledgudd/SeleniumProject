//package test;
//
//import com.google.common.collect.ImmutableMap;
//import io.appium.java_client.AppiumBy;
//import io.appium.java_client.MobileBy;
//import io.appium.java_client.android.AndroidDriver;
//import io.appium.java_client.android.options.UiAutomator2Options;
//import io.appium.java_client.remote.MobileCapabilityType;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.remote.DesiredCapabilities;
//
//import java.net.MalformedURLException;
//import java.net.URL;
//import java.time.Duration;
//import java.util.List;
//
//public class SMSAppTesting {
//    public static void main(String[] args) throws InterruptedException, MalformedURLException {
//        UiAutomator2Options options = new UiAutomator2Options();
//        options.setPlatformName("Android");
//        options.setDeviceName("MyDevice");
//        options.setAutomationName("UiAutomator2");
//        options.setAppPackage("com.google.android.apps.messaging");
//        options.setAppActivity("com.google.android.apps.messaging.ui.ConversationListActivity");
//        options.setAdbExecTimeout(Duration.ofMillis(300000));
//
//        URL url = new URL("http://192.168.29.49:4723/wd/hub");
//        AndroidDriver driver = new AndroidDriver(url, options);
//
//        Thread.sleep(2000);
//
//
//        try {
//            // Handle initial popups (if shown)
//            driver.findElement(By.id("com.google.android.apps.messaging:id/continue_as_button")).click();
//            Thread.sleep(1000);
//            driver.findElement(By.id("com.google.android.apps.messaging:id/conversation_list_spam_popup_positive_button")).click();
//        } catch (Exception e) {
//            System.out.println("No startup popups found, continuing...");
//        }
//
//        // Click on "Start Chat"
//        driver.findElement(By.id("com.google.android.apps.messaging:id/start_chat_fab")).click();
//        Thread.sleep(2000);
//
//        // Locate the "To" field by class
//        try {
//            WebElement toField = driver.findElement(By.className("android.widget.MultiAutoCompleteTextView"));
//            toField.click();
//            toField.sendKeys("kamal");   // Try normal sendKeys
//        } catch (Exception e) {
//            System.out.println("sendKeys failed, using ADB input as fallback...");
//
//            // Fallback: use adb shell input
//            driver.executeScript("mobile: shell", ImmutableMap.of(
//                    "command", "input",
//                    "args", new String[]{"text", "kamal"}
//            ));
//
//
//            WebElement firstSuggestion = driver.findElement(By.xpath((
//                    "//android.view.View[@resource-id='ContactSuggestionList']/android.view.View[1]"
//            )));
//            firstSuggestion.click();
//            Thread.sleep(2000);
//            driver.findElement(By.id("com.google.android.apps.messaging:id/compose_message_text")).sendKeys("Hemlo.....");
//            driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.Button\").instance(2)")).click();
//
//
//        }
//        Thread.sleep(4000);
//        driver.quit();
//    }
//
//    }
//
//
