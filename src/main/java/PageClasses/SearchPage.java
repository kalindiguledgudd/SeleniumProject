//package PageClasses;
//
//import io.appium.java_client.android.AndroidDriver;
//import org.openqa.selenium.*;
//import org.openqa.selenium.interactions.PointerInput;
//import org.openqa.selenium.interactions.Sequence;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import java.time.Duration;
//
//public class SearchPage {
//
//    private AndroidDriver driver;
//    public SearchPage(AndroidDriver driver) {
//        this.driver = driver;
//        PageFactory.initElements(driver, this);
//    }
//
//    @FindBy(id = "com.android.permissioncontroller:id/permission_allow_button")
//    WebElement notificationPermission;
//
//    @FindBy(xpath = "//android.widget.ImageView[@content-desc=\"Search\"]")
//    WebElement searchButton;
//
//    @FindBy(id = "com.google.android.youtube:id/search_edit_text")
//    WebElement input;
//
////    @FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.google.android.youtube:id/text\" and @text=\"appium tutorial for beginners latest\"]")
////    public WebElement content;
//
//    @FindBy(xpath = "//android.support.v7.widget.RecyclerView[@resource-id=\"com.google.android.youtube:id/results\"]/android.view.ViewGroup[1]")
//    public WebElement swipeStrPoint;
//
//    public WebElement getSearchResult(String text) {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//        return wait.until(ExpectedConditions.visibilityOfElementLocated(
//                By.xpath("//android.widget.TextView[@resource-id='com.google.android.youtube:id/text' and contains(@text,'" + text + "')]")
//        ));
//    }
//
//    @FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.google.android.youtube:id/chip_cloud_chip_modern_text\" and @text=\"Unwatched\"]")
//    public WebElement unwatchedElement;
//
//    @FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.google.android.youtube:id/chip_cloud_chip_modern_text\" and @text=\"Recently uploaded\"]")
//    public WebElement recentElement;
//
//    @FindBy(xpath = "//android.view.ViewGroup[@content-desc=\"\uD83D\uDE80 Automation Testing in Telugu | Software Testing Career Guide, CodeVedhika - 87 views - 4 days ago – play Short\"]")
//    public WebElement recentVideo;
//
//    public void allowNotifications() {
//        notificationPermission.click();
//    }
//
//    public void searchOperation(String data) {
//        searchButton.click();
//        input.sendKeys(data);
//    }
//
//    public void playVideo() {
//        recentVideo.click();
//    }
//}
//
