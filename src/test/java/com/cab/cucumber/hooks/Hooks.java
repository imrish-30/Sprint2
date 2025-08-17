package com.cab.cucumber.hooks;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.cab.cucumber.utils.DriverFactory;
import com.cab.cucumber.utils.Reports;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;

public class Hooks {

    public static WebDriver driver;
    private static final Logger logger = Logger.getLogger(Hooks.class);

    @Before
    public void setUp(Scenario scenario) {
        DriverFactory.initDriver("chrome");  // <--- this is required!
        driver = DriverFactory.getDriver();

        Reports.setUpReport();
        Reports.createTest(scenario.getName());

        logger.info("Scenario started: " + scenario.getName());
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            String path = Reports.captureScreenshot(driver, scenario.getName().replaceAll(" ", "_"));
            try {
                Reports.getTest().log(Status.FAIL, "Scenario failed. Screenshot below:")
                        .addScreenCaptureFromPath(path);
            } catch (Exception e) {
                Reports.getTest().log(Status.FAIL, "Scenario failed, but screenshot could not be attached.");
            }
            logger.error("Scenario failed: " + scenario.getName());
        } else {
            Reports.getTest().log(Status.PASS, "Scenario passed successfully");
            logger.info("Scenario passed: " + scenario.getName());
        }

        Reports.flushReport();
        DriverFactory.quitDriver();
    }

    public static WebDriver getDriver() {
        return driver;
    }

    public static Logger getLogger() {
        return logger;
    }

    public static ExtentTest getTest() {
        return Reports.getTest();
    }
}
