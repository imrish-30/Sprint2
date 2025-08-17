Feature: Cab Booking Functionality
  
  @Valid
  Scenario: Submit form with all valid data
    Given user launches the browser and opens the cab booking page
    When user fills the form with valid details
      | Name     | Email            | Phone     | Trip  | CabType | Date       | Time  | Passenger | TripType  |
      | Priya    | priya@email.com  | 9876543210| long  | Mini AC | 2025-08-01 | 10:00 | 2         | oneway    |
    And user clicks on Book Now button
    Then booking confirmation message should be displayed
  
  @MissingName 
  Scenario: Submit form when Name is missing
    Given user launches the browser and opens the cab booking page
    When user fills the form with valid details
      | Name | Email           | Phone     | Trip  | CabType | Date       | Time  | Passenger | TripType  |
      |      | sia@email.com   | 9876543210| long  | Mini AC | 2025-08-01 | 10:00 | 2         | oneway    |
    And user clicks on Book Now button
    Then booking confirmation message should be displayed
  
  @MissingEmail
  Scenario: Submit form when Email is missing
    Given user launches the browser and opens the cab booking page
    When user fills the form with valid details
      | Name   | Email | Phone     | Trip  | CabType | Date       | Time  | Passenger | TripType  |
      | Ria    |       | 9876543210| long  | Mini AC | 2025-08-01 | 11:30 | 3         | oneway    |
    And user clicks on Book Now button
    Then booking confirmation message should be displayed
  
  @MissingPhno
  Scenario: Submit form when Phone is missing
    Given user launches the browser and opens the cab booking page
    When user fills the form with valid details
      | Name   | Email           | Phone | Trip  | CabType | Date       | Time  | Passenger | TripType  |
      | Komal  | komal@gmail.com |       | long  | Mini AC | 2025-08-01 | 09:00 | 1         | oneway    |
    And user clicks on Book Now button
    Then booking confirmation message should be displayed
  
  @MissingTrip
  Scenario: Show error when Trip is not selected
    Given user launches the browser and opens the cab booking page
    When user fills the form with valid details
      | Name     | Email            | Phone     | Trip | CabType | Date       | Time  | Passenger | TripType  |
      | shikha   | shikha@mail.com  | 9876543210|      | Mini AC | 2025-08-01 | 14:00 | 2         | oneway    |
    And user clicks on Book Now button
    Then error message "Please Select the Trip" should be shown under Trip selection
  
  @MissingCabType
  Scenario: Show error when Cab type is not selected
    Given user launches the browser and opens the cab booking page
    When user fills the form with valid details
      | Name     | Email            | Phone     | Trip  | CabType | Date       | Time  | Passenger | TripType  |
      | Radhika  | radhika@mail.com    | 9876543210| local |         | 2025-08-02 | 16:00 | 3         | roundtrip |
    And user clicks on Book Now button
    Then error message "Please Select the Cab Type" should be shown under CabType field

  