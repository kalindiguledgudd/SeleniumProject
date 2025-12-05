//package org.example.TestNGConcept;
//
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//
//import java.io.IOException;
//import java.time.Duration;
//import java.util.Date;
//import java.util.List;
//
//public class Naukri {
//    public static void main(String[] args) throws InterruptedException, IOException {
////        Scanner scan = new Scanner(System.in);
////        System.out.print("Please enter email and press enter:");
//        String email = "kalindig484@gmail.com"; //scan.nextLine();
////        System.out.print("Please enter password and press enter:");
//        String password = "Kali@1996";//scan.nextLine();
//
//
//
//
//        ChromeOptions options = new ChromeOptions();
//        options.setExperimentalOption("excludeSwitches", List.of("enable-automation"));
//        WebDriver driver = new ChromeDriver(options);
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(4000));
//
//
//        NaukriDotCom naukriDotCom = new NaukriDotCom(driver);
//
//        naukriDotCom.loadNaukriHome();
//        naukriDotCom.loginToNaukari(email, password);
//        naukriDotCom.loadNaukariProfilePage();
//        naukriDotCom.scrollToEmploymentDetails();
//        naukriDotCom.updateNaukariProfileHeadLine();
//        Date date = new Date();
//        String timestamp = date.getDate() + "-" + date.getMonth() + "_" + date.getHours() + "-" + date.getMinutes() + "-" + date.getSeconds();
//                naukriDotCom.screenshot(timestamp + "_img.png");
//
//        driver.quit();
//
//    }
//}
