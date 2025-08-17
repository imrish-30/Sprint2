package com.cab.cucumber.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.openqa.selenium.WebDriver;

public class Reports {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();

    public static void setUpReport() {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter("./test-output/ExtentReport.html");
            spark.config().setTheme(Theme.STANDARD);
            spark.config().setReportName("CallTaxi Automation Report");
            spark.config().setDocumentTitle("Test Results");

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("User", System.getProperty("user.name"));
        }
    }

    public static ExtentTest createTest(String testName) {
        ExtentTest test = extent.createTest(testName);
        testThread.set(test);
        return test;
    }

    public static ExtentTest getTest() {
        return testThread.get();
    }

    public static void flushReport() {
        if (extent != null) {
            extent.flush();
        }
    }

    public static void generateReport(WebDriver driver, ExtentTest test, Status status, String message) {
        if (status == Status.FAIL) {
            String path = ScreenshotUtil.captureScreenshot(driver, "Failure");
            try {
                test.log(status, message).addScreenCaptureFromPath(path);
            } catch (Exception e) {
                test.log(status, message + " (Screenshot not attached due to error)");
            }
        } else {
            test.log(status, message);
        }
    }

    public static String captureScreenshot(WebDriver driver, String name) {
        return ScreenshotUtil.captureScreenshot(driver, name);
    }
}