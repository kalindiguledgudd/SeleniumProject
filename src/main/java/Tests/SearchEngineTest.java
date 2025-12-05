//package Tests;
//
//import Base.BaseClass;
//import PageClasses.SearchPage;
//import Utils.GestureUtils;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.annotations.Test;
//
//import java.time.Duration;
//
//public class SearchEngineTest extends BaseClass {
//
//    @Test
//    public void test() throws InterruptedException {
//        SearchPage searchPage = new SearchPage(driver);
//        GestureUtils gesture = new GestureUtils(driver);
//        Thread.sleep(2000);
//        searchPage.allowNotifications();
//        Thread.sleep(3000);
//        searchPage.searchOperation("Appium tutorials for beginners");
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//        WebElement result = searchPage.getSearchResult("appium tutorial for beginners latest");
//
//        gesture.tap(result.getLocation().getX(), result.getLocation().getY());
//        WebElement result1 = wait.until(ExpectedConditions.visibilityOf(searchPage.swipeStrPoint));
//        gesture.swipe(searchPage.swipeStrPoint.getLocation().getX(), searchPage.swipeStrPoint.getLocation().getY(), searchPage.swipeStrPoint.getLocation().getX(), 500, 2000);
//
//        WebElement result2 = wait.until(ExpectedConditions.visibilityOf(searchPage.unwatchedElement));
//        gesture.swipeLeftFromElement(result2,400);
//        Thread.sleep(2000);
//
//        searchPage.recentElement.click();
//
//        Thread.sleep(2000);
//        searchPage.playVideo();
//
//        Thread.sleep(5000);
//
//    }
//}
