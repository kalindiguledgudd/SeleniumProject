//package Utils;
//
//import io.appium.java_client.AppiumDriver;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.interactions.PointerInput;
//import org.openqa.selenium.interactions.Sequence;
//
//import java.time.Duration;
//import java.util.Arrays;
//
//
//public class GestureUtils {
//
//        private AppiumDriver driver;
//
//        public GestureUtils(AppiumDriver driver) {
//            this.driver = driver;
//        }
//
//        // Swipe from (startX, startY) → (endX, endY)
//        public void swipe(int startX, int startY, int endX, int endY, int durationMs) {
//            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
//            Sequence swipe = new Sequence(finger, 1);
//
//            swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
//            swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
//            swipe.addAction(finger.createPointerMove(Duration.ofMillis(durationMs),
//                    PointerInput.Origin.viewport(), endX, endY));
//            swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
//
//            driver.perform(Arrays.asList(swipe));
//        }
//
//    public void swipeLeftFromElement(org.openqa.selenium.WebElement el, int distance) {
//        int startX = el.getLocation().getX() + el.getSize().getWidth() - 5; // near right edge
//        int startY = el.getLocation().getY() + (el.getSize().getHeight() / 2);
//
//        int endX = startX - distance;
//        int endY = startY;
//
//        swipe(startX, startY, endX, endY, 600);
//    }
//
//    // Tap at given (x, y)
//        public void tap(int x, int y) {
//            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
//            Sequence tap = new Sequence(finger, 1);
//
//            tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y));
//            tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
//            tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
//
//            driver.perform(Arrays.asList(tap));
//        }
//
//        // Long press at given (x, y)
//        public void longPress(int x, int y, int durationMs) {
//            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
//            Sequence longPress = new Sequence(finger, 1);
//
//            longPress.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y));
//            longPress.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
//            longPress.addAction(new org.openqa.selenium.interactions.Pause(finger, Duration.ofMillis(durationMs)));
//            longPress.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
//
//            driver.perform(Arrays.asList(longPress));
//        }
//    }
//
