package utils;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;
    public static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    public static ExtentReports getInstance() {

        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter("reports/Spark.html");



            extent = new ExtentReports();
            extent.attachReporter(spark);
        }

        return extent;
    }

    public static void setTest(ExtentTest extentTest) {
        test.set(extentTest);
    }

    public static ExtentTest getTest() {
        return test.get();
    }
}