package com.cab.cucumber.StepDefinitions;

import com.cab.cucumber.pages.ServicePage;
import com.cab.cucumber.utils.*;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class ServiceSteps {

    ServicePage servicePage = new ServicePage(DriverFactory.getDriver());

    @Given("User is on Home Page")
    public void user_is_on_home_page() {
        DriverFactory.getDriver().get("https://webapps.tekstac.com/SeleniumApp2/CallTaxiService/services.html");
    }

    @When("User clicks on {string} cab service")
    public void user_clicks_on_cab_service(String cabType) {
        servicePage.clickCabService(cabType);
        servicePage.switchToCabDetailsPage();
    }

    @Then("User should be navigated to {string} cab details page")
    public void user_should_be_navigated_to_cab_details_page(String cabType) {
        boolean isOnCorrectPage = servicePage.isOnCabDetailsPage(cabType);
        Assert.assertTrue(isOnCorrectPage, "Not on expected cab details page for: " + cabType);
    }

    @Then("{string} cab details should be displayed correctly")
    public void cab_details_should_be_displayed_correctly(String cabType) {
        boolean detailsDisplayed = servicePage.areCabDetailsDisplayed(cabType);
        Assert.assertTrue(detailsDisplayed, cabType + " cab details not displayed.");
        servicePage.closeCabDetailsTab(); // ✅ Cleanly close the tab
    }
}