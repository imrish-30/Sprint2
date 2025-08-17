package com.cab.cucumber.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ServicePage {

    WebDriver driver;
    WebDriverWait wait;
    String originalWindow;

    public ServicePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickCabService(String cabType) {
        this.originalWindow = driver.getWindowHandle();
        String lowerCabType = cabType.toLowerCase();
        By cabLink = By.xpath("//td[@class='" + lowerCabType + "']/a");
        wait.until(ExpectedConditions.elementToBeClickable(cabLink)).click();
    }

    public void switchToCabDetailsPage() {
        wait.until(driver -> driver.getWindowHandles().size() > 1);
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(originalWindow)) {
                driver.switchTo().window(handle);
                break;
            }
        }

        // Wait for the page to load completely
        wait.until(webDriver ->
                ((JavascriptExecutor) webDriver).executeScript("return document.readyState").equals("complete"));
    }

    public boolean isOnCabDetailsPage(String cabType) {
        // Optional logging
        System.out.println("Current Page Title: " + driver.getTitle());
        return driver.getPageSource().toLowerCase().contains(cabType.toLowerCase());
    }

    public boolean areCabDetailsDisplayed(String cabType) {
        return driver.getPageSource().toLowerCase().contains(cabType.toLowerCase());
    }

    public void closeCabDetailsTab() {
        driver.close(); // Close current tab
        driver.switchTo().window(originalWindow); // Switch back to Services page
    }
}

