//package org.example.TestNGConcept;
//
//import org.apache.commons.io.FileUtils;
//import org.openqa.selenium.*;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import java.io.File;
//import java.io.IOException;
//import java.time.Duration;
//import java.util.List;
//
//public class NaukriDotCom {
//
//    private static final String home_url = "https://www.naukri.com/";
//
//    private WebDriver driver;
//
//    public NaukriDotCom(WebDriver driver) {
//        this.driver = driver;
//    }
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//
//    public void loadNaukriHome() {
//        driver.get(home_url);
//    }
//
//    public void loginToNaukari(String userName, String password) {
//        driver.findElement(By.xpath("//*[@id=\"login_Layer\"]")).click();
//        driver.findElement(By.xpath("//*[@id=\"root\"]/div[4]/div[2]/div/div/div[2]/div/form/div[2]/input")).sendKeys(userName);
//        driver.findElement(By.xpath("//*[@id=\"root\"]/div[4]/div[2]/div/div/div[2]/div/form/div[3]/input")).sendKeys(password);
//        driver.findElement(By.xpath("//*[@id=\"root\"]/div[4]/div[2]/div/div/div[2]/div/form/div[6]/button")).submit();
//    }
//
//    public void loadNaukariProfilePage()  {
//        //wait.until(ExpectedConditions.visibilityOfElementLocated(By.partialLinkText(" profile"))).click();
//        driver.findElement(By.partialLinkText(" profile")).click();
//
//    }
//
//    public void scrollToEmploymentDetails(){
//        WebElement careerProfile = driver.findElement(By.xpath("/html/body/div[3]/div/div/span/div/div/div/div/div/div[2]/div[2]/div[4]/div/div/div[1]/span[2]"));
//        JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
//        jsExecutor.executeScript("window.scrollTo(arguments[0],arguments[1])",careerProfile.getLocation().getX(),careerProfile.getLocation().getY());
//    }
//
//    public void updateNaukariProfileHeadLine() throws InterruptedException {
//        JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
//        List<String> elementList = List.of("I have been a testing engineer since 2019 in Nissan and General motors project.", "I have been a testing engineer since 2019 in Nissan and General motors project. I have experience in manual and automation testing.");
//        for(String element : elementList){
//            driver.findElement(By.xpath("//*[@id=\"lazyEmployment\"]/div/div/div/div[2]/div[1]/div[1]/span[2]")).click();
//            WebElement textField = driver.findElement(By.id("jobDescription"));
//            jsExecutor.executeScript("window.scrollTo(arguments[0],arguments[1])",textField.getLocation().getX(),textField.getLocation().getY());
//            textField.clear();
//            textField.sendKeys(element);
//            driver.findElement(By.xpath("//*[@id=\"submitEmployment\"]")).click();
//            Thread.sleep(2000);
//
//        }
//    }
//
//    public void screenshot(String fileName) throws IOException, InterruptedException {
//       /* JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
//        WebElement element = driver.findElement(By.xpath("//div[contains(@class,'s12')]/div[@class='hdn']/span[1]"));
//        Thread.sleep(3000);
//        jsExecutor.executeScript("window.scrollTo(arguments[0],arguments[1])",element.getLocation().getX(),element.getLocation().getY());*/
//        driver.navigate().refresh();
//        Thread.sleep(1000);
//        TakesScreenshot ts = (TakesScreenshot) driver;
//        File file = ts.getScreenshotAs(OutputType.FILE);
//        FileUtils.copyFile(file, new File("./Screenshots/"+fileName));
//    }
//}
