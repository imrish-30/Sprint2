package com.cab.cucumber.pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    @FindBy(xpath = "//a[text()='Home']")
    public WebElement home;

    @FindBy(xpath = "//a[text()='About']")
    public WebElement about;

    @FindBy(xpath = "//a[text()='Services']")
    public WebElement service;

    @FindBy(xpath = "//a[text()='Booking']")
    public WebElement booking;

    @FindBy(xpath = "//a[text()='Contact']")
    public WebElement contact;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void clickService() {
        service.click();
    }
}





