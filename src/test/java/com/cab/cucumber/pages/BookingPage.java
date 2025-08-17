package com.cab.cucumber.pages;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.cab.cucumber.utils.*;
import org.apache.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BookingPage {

    WebDriver driver;
    WebDriverWait wait;
    Logger logger = Logger.getLogger(BookingPage.class); 

    // Locators
    By nameInput = By.id("fullname");
    By phoneInput = By.id("phonenumber");
    By emailInput = By.id("email");
    By longTrip = By.id("long");
    By localTrip = By.id("local");
    By cabSelect = By.id("cabselect");
    By cabTypeSelect = By.id("cabType");
    By pickupDate = By.id("pickupdate");
    By pickupTime = By.id("pickuptime");
    By passengerCount = By.id("passenger");
    By oneWay = By.id("oneway");
    By roundTrip = By.id("roundtrip");
    By bookNowBtn = By.id("submitted");
    By confirmMsg = By.id("confirm");

    // Error locators
    By nameError = By.id("invalidname");
    By phoneError = By.id("invalidphno");
    By emailError = By.id("invalidemail");
    By tripError = By.id("invalidtrip");
    By cabError = By.id("invalidcab");
    By timeError = By.id("invalidtime");
    By passengerError = By.id("invalidcount");

    public BookingPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        logger.info("BookingPage initialized");
    }

    public void enterName(String name) {
        driver.findElement(nameInput).clear();
        if (name != null && !name.trim().isEmpty()) {
            driver.findElement(nameInput).sendKeys(name);
            logger.info("Entered name: " + name);
        } else {
            logger.info("Name field left empty");
        }
    }

    public void enterPhone(String phone) {
        driver.findElement(phoneInput).clear();
        if (phone != null && !phone.trim().isEmpty()) {
            driver.findElement(phoneInput).sendKeys(phone);
            logger.info("Entered phone: " + phone);
        } else {
            logger.info("Phone field left empty");
        }
    }

    public void enterEmail(String email) {
        driver.findElement(emailInput).clear();
        if (email != null && !email.trim().isEmpty()) {
            driver.findElement(emailInput).sendKeys(email);
            logger.info("Entered email: " + email);
        } else {
            logger.info("Email field left empty");
        }
    }

    public void chooseTrip(String type) {
        if (type == null || type.trim().isEmpty()) {
            logger.info("Trip type not selected - left empty");
            return;
        }
        if (type.equalsIgnoreCase("long")) {
            driver.findElement(longTrip).click();
            logger.info("Selected trip type: Long");
        } else if (type.equalsIgnoreCase("local")) {
            driver.findElement(localTrip).click();
            logger.info("Selected trip type: Local");
        }
    }

    public void selectCab(String cab) {
        if (cab != null && !cab.trim().isEmpty()) {
            new Select(driver.findElement(cabSelect)).selectByVisibleText(cab);
            logger.info("Selected cab: " + cab);
        } else {
            logger.info("Cab selection left empty");
        }
    }

    public void selectCabType(String type) {
        if (type != null && !type.trim().isEmpty()) {
            new Select(driver.findElement(cabTypeSelect)).selectByVisibleText(type);
            logger.info("Selected cab type: " + type);
        } else {
            logger.info("Cab type selection left empty");
        }
    }

    public void enterPickupDate(String date) {
        driver.findElement(pickupDate).clear();
        if (date != null && !date.trim().isEmpty()) {
            driver.findElement(pickupDate).sendKeys(date);
            logger.info("Entered pickup date: " + date);
        } else {
            logger.info("Pickup date left empty");
        }
    }

    public void enterPickupTime(String time) {
        driver.findElement(pickupTime).clear();
        if (time != null && !time.trim().isEmpty()) {
            driver.findElement(pickupTime).sendKeys(time);
            logger.info("Entered pickup time: " + time);
        } else {
            logger.info("Pickup time left empty");
        }
    }

    public void selectPassengerCount(String count) {
        if (count != null && !count.trim().isEmpty()) {
            new Select(driver.findElement(passengerCount)).selectByVisibleText(count);
            logger.info("Selected passenger count: " + count);
        } else {
            logger.info("Passenger count left empty");
        }
    }

    public void chooseTripType(String type) {
        if (type == null || type.trim().isEmpty()) {
            logger.info("Trip type not selected - left empty");
            return;
        }
        if (type.equalsIgnoreCase("oneway")) {
            driver.findElement(oneWay).click();
            logger.info("Selected trip type: One Way");
        } else if (type.equalsIgnoreCase("roundtrip")) {
            driver.findElement(roundTrip).click();
            logger.info("Selected trip type: Round Trip");
        }
    }

    public void clickBookNow() {
        driver.findElement(bookNowBtn).click();
        logger.info("Clicked Book Now button");
    }

    public String getConfirmationMessage() {
        try {
            String message = driver.findElement(confirmMsg).getText();
            logger.info("Retrieved confirmation message: " + message);
            return message;
        } catch (Exception e) {
            logger.error("Failed to get confirmation message: " + e.getMessage());
            return "";
        }
    }

    private boolean validateErrorMessage(By locator, String expected, String fieldName, ExtentTest test, String screenshotName) {
        boolean result = false;
        logger.info("Validating " + fieldName + " error message. Expected: " + expected);
        
        try {
            
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            
           
            wait.until(driver -> {
                try {
                    WebElement element = driver.findElement(locator);
                    String text = element.getText().trim();
                    return !text.isEmpty() && text.length() >= expected.length() - 5; 
                } catch (Exception e) {
                    return false;
                }
            });
            
            String actual = driver.findElement(locator).getText().trim();
            if (actual.equalsIgnoreCase(expected)) {
                logger.info(fieldName + " error validation PASSED. Actual: " + actual);
                Reports.generateReport(driver, test, Status.PASS, "Expected " + fieldName + " error shown: '" + actual + "'");
                result = true;
            } else {
                logger.error(fieldName + " error validation FAILED. Expected: " + expected + ", Actual: " + actual);
                Reports.generateReport(driver, test, Status.FAIL, "Unexpected " + fieldName + " error: '" + actual + "'");
            }
        } catch (TimeoutException e) {
            logger.error(fieldName + " error message not shown within timeout period");
            Reports.generateReport(driver, test, Status.FAIL, fieldName + " error message not shown (Timeout)");
        }

        
        if (!result) {
            logger.info("Taking screenshot for failed " + fieldName + " validation");
            
            try {
                wait.until(ExpectedConditions.or(
                    ExpectedConditions.visibilityOfElementLocated(locator),
                    ExpectedConditions.presenceOfElementLocated(locator)
                ));
            } catch (TimeoutException e) {
                
            }
            
            String screenshot = Reports.captureScreenshot(driver, screenshotName);
            try {
                test.info("Screenshot on " + fieldName + " error").addScreenCaptureFromPath(screenshot);
                logger.info("Screenshot captured and added to report: " + screenshotName);
            } catch (Exception ignored) {
                logger.error("Failed to attach screenshot to report");
            }
        }

        return result;
    }

    public boolean getNameError(String expected, ExtentTest test) {
        return validateErrorMessage(nameError, expected, "Name", test, "Invalid_Name_Error");
    }

    public boolean getPhoneError(String expected, ExtentTest test) {
        return validateErrorMessage(phoneError, expected, "Phone", test, "Invalid_Phone_Error");
    }

    public boolean getEmailError(String expected, ExtentTest test) {
        return validateErrorMessage(emailError, expected, "Email", test, "Invalid_Email_Error");
    }

    public boolean getTripError(String expected, ExtentTest test) {
        return validateErrorMessage(tripError, expected, "Trip", test, "Invalid_Trip_Error");
    }

    public boolean getCabError(String expected, ExtentTest test) {
        return validateErrorMessage(cabError, expected, "Cab", test, "Invalid_Cab_Error");
    }

    public boolean getTimeError(String expected, ExtentTest test) {
        return validateErrorMessage(timeError, expected, "Time", test, "Invalid_Time_Error");
    }

    public boolean getPassengerError(String expected, ExtentTest test) {
        return validateErrorMessage(passengerError, expected, "Passenger", test, "Invalid_Passenger_Error");
    }
}