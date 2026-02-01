Feature: End-to-End Car Booking

  Scenario Outline: User successfully books a car
    Given the user is on the homepage
    When the user logs in with email "<email>" and password "<password>"
    And the user selects the car with the details "<carName>", "<carYear>", and "<carPrice>"
    And the user fills in the car booking details with pick-up date "<pickUpDate>", return date "<returnDate>", child seat "<childSeat>", baby chair "<babyChair>", GPS "<GPS>", trailer "<Trailer>", roof rack "<RoofRack>"
    And the user fills in the booking order details with first name "<firstName>", last name "<lastName>", email "<email>", phone "<phone>", address "<address>", city "<city>", state "<state>", zip "<zip>" and additional info "<additionalInfo>"
    And the user places the order "<coupon>"
    Then the car booking should be successfully placed

    Examples:
      | email               | password                 | carName       | carYear | carPrice      | pickUpDate | returnDate | childSeat | babyChair | GPS  | Trailer | RoofRack | firstName | lastName | phone    | address    | city      | state         | zip    | additionalInfo                   | coupon    |
      | test2@gmail.com     | R33ZL1mJUeMp1OIP          | Toyota Sportage | 2024    | ₹2500/day     | 02/01/2026 | 02/05/2026 | true      | false     | true | true    | false    | Test2     | Test2    |          | New Town  | Kolkata   | West Bengal   | 760056 | This is testing booking order for the Car | FIRSTBOOK |
