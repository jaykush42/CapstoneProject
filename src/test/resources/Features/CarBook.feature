Feature: Complete Car Booking Flow

  Scenario Outline: End-to-End Car Booking Process

    Given User opens the browser
    When User enters the application URL

    # Search Car from Home Page
    Then User verifies the application logo
    And User clicks on login button

     # Login to Application
    When User enters username "<Email>" and password "<Password>"
    And User clicks on login button
    Then User should be logged in successfully

    And User enters search details with location "<Location>", pickup date "<PickupDate>", and return date "<ReturnDate>"
    And User clicks on search

    # Select Car from Search List
    Then User selects the car "<CarName>"

    # User at Car Detail Page
    When User navigates to the car details page, verifies car "<CarName>"
    Then User selects pickup date "<BookingPickupDate>" and return date "<BookingReturnDate>"
    And User selects additional options "<ExtraOptions>"
    And User clicks on book button

    # Fill Booking Details and Place Order
    When User is on booking details page
    And User enters booking details with full name "<FullName>", mobile number "<MobileNumber>", and address "<Address>"
    And User places the order
    Then User should see booking confirmation message

    Examples:
      | Location | PickupDate | ReturnDate | CarName      | BookingPickupDate | BookingReturnDate | ExtraOptions     | Email            | Password  | FullName     | MobileNumber | Address        |
      | Kolkata  | 10-02-2026 | 15-02-2026 | Honda Amaze 2023 ₹1700/day | 12-02-2026        | 18-02-2026        | GPS, Child Seat  | test1@gmail.com  | Test1@123 | Rahul Sharma | 9876543210   | Delhi, India  |
