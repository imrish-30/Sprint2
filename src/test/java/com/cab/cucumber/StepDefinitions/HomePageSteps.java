package com.cab.cucumber.StepDefinitions;

import com.aventstack.extentreports.Status;
import com.cab.cucumber.hooks.Hooks;
import com.cab.cucumber.pages.HomePage;
import com.cab.cucumber.utils.ScreenshotUtil;
import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class HomePageSteps {

    WebDriver driver = Hooks.getDriver();
    HomePage homePage = new HomePage(driver);
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    @Given("User is on the Home Page")
    public void user_is_on_the_home_page() {
        driver.get("https://webapps.tekstac.com/SeleniumApp2/CallTaxiService/Home.html");
        Hooks.getTest().log(Status.INFO, "Navigated to Home Page");
    }

    @When("User clicks on top menu {string}")
    public void user_clicks_on_top_menu(String option) {
        try {
            // Normalize option text
            String opt = option.toLowerCase();
            Map<String, Runnable> clickActions = new HashMap<>();
            clickActions.put("home", () -> wait.until(ExpectedConditions.elementToBeClickable(homePage.home)).click());
            clickActions.put("about", () -> wait.until(ExpectedConditions.elementToBeClickable(homePage.about)).click());
            clickActions.put("services", () -> wait.until(ExpectedConditions.elementToBeClickable(homePage.service)).click());
            clickActions.put("booking", () -> wait.until(ExpectedConditions.elementToBeClickable(homePage.booking)).click());
            clickActions.put("contact", () -> wait.until(ExpectedConditions.elementToBeClickable(homePage.contact)).click());

            if (clickActions.containsKey(opt)) {
                clickActions.get(opt).run();
                Hooks.getTest().log(Status.INFO, "Clicked on top menu: " + option);
            } else {
                throw new IllegalArgumentException("Unknown menu option: " + option);
            }

        } catch (Exception e) {
            String path = ScreenshotUtil.captureScreenshot(driver, "MenuClick_" + option);
            Hooks.getTest().log(Status.FAIL, "Failed to click menu: " + option)
                    .addScreenCaptureFromPath(path);
            Assert.fail("Click on top menu failed: " + option + " - " + e.getMessage());
        }
    }

    @Then("User should be taken to the {string} page")
    public void user_should_be_taken_to_the_page(String section) {
        String expected = section.toLowerCase();

        try {
            wait.until(ExpectedConditions.urlContains(expected));
        } catch (Exception e) {
            // Fall through to log error if URL doesn’t match
        }

        String actualUrl = driver.getCurrentUrl().toLowerCase();

        if (actualUrl.contains(expected)) {
            Hooks.getTest().log(Status.PASS, "Navigated to " + section + " page");
        } else {
            String path = ScreenshotUtil.captureScreenshot(driver, "Nav_" + section);
            Hooks.getTest().log(Status.FAIL, "Did not land on " + section + " page")
                    .addScreenCaptureFromPath(path);
        }

        Assert.assertTrue("Failed to navigate to " + section + " page", actualUrl.contains(expected));
    }
    
}
