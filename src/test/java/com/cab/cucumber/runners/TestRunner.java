package com.cab.cucumber.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/com/cab/cucumber/features",
        glue = {"com.cab.cucumber.StepDefinitions", "com.cab.cucumber.hooks"},
        plugin = {"pretty", "html:target/cucumber-reports.html", "json:target/cucumber.json", "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},
        monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
}

