//package test;
//import io.appium.java_client.android.AndroidDriver;
//import io.appium.java_client.android.options.UiAutomator2Options;
//import io.appium.java_client.remote.MobileCapabilityType;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.remote.DesiredCapabilities;
//import java.net.MalformedURLException;
//import java.net.URL;
//import java.time.Duration;
//import java.util.Set;
//import org.openqa.selenium.By;
//
//
//public class InstagramAppTesting {
//    public static void main(String[] args) throws MalformedURLException, InterruptedException {
//        UiAutomator2Options options = new UiAutomator2Options();
//        options.setPlatformName("Android");
//        options.setDeviceName("MyDevice");
//        options.setAutomationName("UiAutomator2");
//        options.setAppPackage("com.instagram.android");
//        options.setAppActivity("com.instagram.mainactivity.LauncherActivity");
//        options.setAdbExecTimeout(Duration.ofSeconds(120));
//
//
//        URL url = new URL("http://0.0.0.0:4723/wd/hub");
//        AndroidDriver driver = new AndroidDriver(url, options);
//
//        // -------------------------------
//        // 4. List all contexts (Native + WebView)
//        // -------------------------------
//        Set<String> contexts = driver.getContextHandles();
//        System.out.println("Available contexts: " + contexts);
//
//        // -------------------------------
//        // 5. Switch to WebView (if any)
//        // -------------------------------
//        for (String context : contexts) {
//            if (context.contains("WEBVIEW")) {
//                driver.context(context);
//                System.out.println("Switched to context: " + context);
//                break;
//            }
//        }
//
//        // Example: interact with WebView (Instagram ads or links)
//        try {
//            WebElement someWebElement = driver.findElement(By.tagName("a"));
//            System.out.println("Found a link in WebView: " + someWebElement.getAttribute("href"));
//        } catch (Exception e) {
//            System.out.println("No web elements found or WebView not loaded: " + e.getMessage());
//        }
//
//        // -------------------------------
//        // 6. Switch back to native
//        // -------------------------------
//        driver.context("NATIVE_APP");
//        System.out.println("Switched back to native app.");
//
//        // -------------------------------
//        // 7. Quit driver
//        // -------------------------------
//        driver.quit();
//        System.out.println("Test completed. Driver quit successfully.");
//    }
//
//    }
//
//
