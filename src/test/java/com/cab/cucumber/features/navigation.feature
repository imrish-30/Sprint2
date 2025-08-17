Feature: Top Navigation Bar Functionality

  Scenario: Navigate to Home page
    Given User is on the Home Page
    When User clicks on top menu "Home"
    Then User should be taken to the "Home" page

  Scenario: Navigate to About page
    Given User is on the Home Page
    When User clicks on top menu "About"
    Then User should be taken to the "About" page

  Scenario: Navigate to Services page
    Given User is on the Home Page
    When User clicks on top menu "Services"
    Then User should be taken to the "Services" page

  Scenario: Navigate to Booking page
    Given User is on the Home Page
    When User clicks on top menu "Booking"
    Then User should be taken to the "Booking" page

  Scenario: Navigate to Contact page
    Given User is on the Home Page
    When User clicks on top menu "Contact"
    Then User should be taken to the "Contact" page