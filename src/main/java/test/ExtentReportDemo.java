//package test;
//
//import com.aventstack.extentreports.reporter.ExtentSparkReporter;
//import org.testng.annotations.AfterSuite;
//import org.testng.annotations.BeforeSuite;
//import com.aventstack.extentreports.ExtentReports;
//import com.aventstack.extentreports.ExtentTest;
//
//public class ExtentReportDemo {
//    static ExtentReports extent;
//    static ExtentSparkReporter spark;
//        @BeforeSuite
//        public void setUpReport() {
//            extent = new ExtentReports();
//            spark = new ExtentSparkReporter("target/Spark/Spark.html");
//            extent.attachReporter(spark);
//
//        }
//
//        @AfterSuite
//    public void tearDownReoprt() {
//            extent.flush();
//        }
//    }
//
