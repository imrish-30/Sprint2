Feature: Cab Services Navigation and Details Display

  Scenario: Verify Mini cab service link and details
    Given User is on Home Page
    When User clicks on "Mini" cab service
    Then User should be navigated to "Mini" cab details page
    And "Mini" cab details should be displayed correctly

  Scenario: Verify Sedan cab service link and details
    Given User is on Home Page
    When User clicks on "Sedan" cab service
    Then User should be navigated to "Sedan" cab details page
    And "Sedan" cab details should be displayed correctly

  Scenario: Verify Micro cab service link and details
    Given User is on Home Page
    When User clicks on "Micro" cab service
    Then User should be navigated to "Micro" cab details page
    And "Micro" cab details should be displayed correctly

  Scenario: Verify SUV cab service link and details
    Given User is on Home Page
    When User clicks on "SUV" cab service
    Then User should be navigated to "SUV" cab details page
    And "SUV" cab details should be displayed correctly

