package com.cab.cucumber.StepDefinitions;

import com.cab.cucumber.hooks.Hooks;
import com.cab.cucumber.pages.BookingPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;

import java.util.Map;

import static org.junit.Assert.assertTrue;

public class BookingSteps {

    WebDriver driver;
    BookingPage bookingPage;
    Logger logger = Logger.getLogger(BookingSteps.class);

    public BookingSteps() {
        this.driver = Hooks.getDriver();
        this.bookingPage = new BookingPage(driver);
    }

    @Given("user launches the browser and opens the cab booking page")
    public void user_launches_the_browser_and_opens_the_cab_booking_page() {
        driver.get("https://webapps.tekstac.com/SeleniumApp2/CallTaxiService/booking.html");
        logger.info("Opened Booking Page");
    }

    @When("user fills the form with valid details")
    public void user_fills_the_form_with_valid_details(DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps().get(0);

        bookingPage.enterName(data.get("Name"));
        bookingPage.enterEmail(data.get("Email"));
        bookingPage.enterPhone(data.get("Phone"));
        bookingPage.chooseTrip(data.get("Trip"));

        String cabType = data.get("CabType");
        if (cabType != null && !cabType.trim().isEmpty() && cabType.contains(" ")) {
            String[] cab = cabType.split(" ");
            bookingPage.selectCab(cab[0]);
            bookingPage.selectCabType(cab[1]);
        } else if (cabType != null && !cabType.trim().isEmpty()) {
            // Handle single word cab type if needed
            bookingPage.selectCab(cabType);
        }

        bookingPage.enterPickupDate(data.get("Date"));
        bookingPage.enterPickupTime(data.get("Time"));
        
        String passenger = data.get("Passenger");
        if (passenger != null && !passenger.trim().isEmpty()) {
            bookingPage.selectPassengerCount(passenger);
        }
        
        bookingPage.chooseTripType(data.get("TripType"));
    }

    @And("user clicks on Book Now button")
    public void user_clicks_on_book_now_button() {
        bookingPage.clickBookNow();
    }

    @Then("booking confirmation message should be displayed")
    public void booking_confirmation_message_should_be_displayed() {
        String confirmation = bookingPage.getConfirmationMessage();
        assertTrue("Booking confirmation message is incorrect!",
                confirmation.contains("Confirmed") || confirmation.contains("Booking"));
        logger.info("Booking confirmed: " + confirmation);
    }

    @Then("error message {string} should be shown under Name field")
    public void error_message_should_be_shown_under_name_field(String expected) {
        assertTrue("Name error not shown as expected.",
                bookingPage.getNameError(expected, Hooks.getTest()));
    }

    @Then("error message {string} should be shown under Phone field")
    public void error_message_should_be_shown_under_phone_field(String expected) {
        assertTrue("Phone error not shown as expected.",
                bookingPage.getPhoneError(expected, Hooks.getTest()));
    }

    @Then("error message {string} should be shown under Email field")
    public void error_message_should_be_shown_under_email_field(String expected) {
        assertTrue("Email error not shown as expected.",
                bookingPage.getEmailError(expected, Hooks.getTest()));
    }

    @Then("error message {string} should be shown under Trip selection")
    public void error_message_should_be_shown_under_trip_field(String expected) {
        assertTrue("Trip error not shown as expected.",
                bookingPage.getTripError(expected, Hooks.getTest()));
    }

    @Then("error message {string} should be shown under CabType field")
    public void error_message_should_be_shown_under_cab_type_field(String expected) {
        assertTrue("Cab Type error not shown as expected.",
                bookingPage.getCabError(expected, Hooks.getTest()));
    }

    @Then("error message {string} should be shown under Time field")
    public void error_message_should_be_shown_under_time_field(String expected) {
        assertTrue("Time error not shown as expected.",
                bookingPage.getTimeError(expected, Hooks.getTest()));
    }

    @Then("error message {string} should be shown under Passenger count")
    public void error_message_should_be_shown_under_passenger_field(String expected) {
        assertTrue("Passenger error not shown as expected.",
                bookingPage.getPassengerError(expected, Hooks.getTest()));
    }
}