//import io.appium.java_client.android.AndroidDriver;
//import io.appium.java_client.remote.MobileCapabilityType;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.remote.DesiredCapabilities;
//import java.net.URL;
//import java.net.MalformedURLException;
//
//
//public class AppiumFirstProgram {
//	public static void main(String[] args) throws MalformedURLException {
//		DesiredCapabilities dc = new DesiredCapabilities();
//		dc.setCapability(MobileCapabilityType.AUTOMATION_NAME, "Appium");
//		dc.setCapability(MobileCapabilityType.PLATFORM_NAME, "Android");
//		dc.setCapability(MobileCapabilityType.PLATFORM_VERSION, "15");
//		dc.setCapability(MobileCapabilityType.DEVICE_NAME, "Android");
//		dc.setCapability(MobileCapabilityType.APP, "C:\\Users\\anush\\Downloads\\Android.SauceLabs.Mobile.Sample.app.2.7.1.apk");
//
//		URL url = new URL("http://192.168.29.49:4723/wd/hub");
//		AndroidDriver<WebElement> driver = new AndroidDriver<WebElement>(url, dc);
//
//		driver.quit();
//	}
//}
