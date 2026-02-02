package StepDefinition;

import Base.Browser;
import Pages.*;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import java.util.ArrayList;
import java.util.List;
import Hooks.Hooks;

public class CarBookStepDefinitions {

    @Given("the user is on the homepage")
    public void the_user_is_on_the_homepage() throws Exception {
        try {
            // Navigate to the homepage
            System.out.println("Home Page ...");
            Browser.navigate();
        } catch (Exception e) {
            System.out.println("Error while navigating on Home Page");
        }
    }

    @When("the user logs in with email {string} and password {string}")
    public void the_user_logs_in_with_email_and_password(String email, String password) throws Exception {
        try {
            HomePage homePage = new HomePage();
            homePage.verifyHomeLogo();

            Hooks.extentTest.info("User logs in with email.");
            Utils.Capture.screenShot("HomePage");
            Hooks.extentTest.addScreenCaptureFromPath("../ScreenShots/HomePage.png");

            // Navigate to login page and perform login
            System.out.println("Logging in with email and password");
            homePage.clickOnUserLoginButton();

            UserLoginPage userLoginPage = new UserLoginPage();
            userLoginPage.login(email, password);

            Hooks.extentTest.pass("Step passed: User logs in with email.");
        } catch (Exception e) {
            // Log failure
            Utils.Capture.screenShot("LoginPage");
            Hooks.extentTest.addScreenCaptureFromPath("../ScreenShots/" + "LoginPage" + ".png");
            Hooks.extentTest.fail("Step failed: User logs in with email " + email);
            throw e;
        }
    }

    @When("the user selects the car with the details {string}, {string}, and {string}")
    public void the_user_selects_the_car_with_the_details_and(String carName, String carYear, String carPrice) throws Exception {
        try {
            Hooks.extentTest.info("User selects the car ");
            // Select the car based on the details
            System.out.println("Selecting car: " + carName + " " + carYear + " with price: " + carPrice);
            SearchedPage searchedPage = new SearchedPage();
            searchedPage.selectCar(carName + " " + carYear + " " + carPrice);

            Hooks.extentTest.pass("Step passed: User selects the car ");
        } catch (Exception e) {
            Utils.Capture.screenShot("SearchingCar");
            Hooks.extentTest.addScreenCaptureFromPath("../ScreenShots/" + "SearchingCar" + ".png");
            Hooks.extentTest.fail("Step failed: User selects the car " + carName + " " + carYear + " with price " + carPrice);
            throw e;
        }
    }

    @When("the user fills in the car booking details with pick-up date {string}, return date {string}, child seat {string}, baby chair {string}, GPS {string}, trailer {string}, roof rack {string}")
    public void the_user_fills_in_the_car_booking_details_with_pick_up_date_return_date_child_seat_baby_chair_gps_trailer_roof_rack(
            String pickUpDate, String returnDate, String childSeat, String babyChair, String GPS, String Trailer, String RoofRack) throws Exception {
        try {
            Hooks.extentTest.info("User fills in the car booking details with pick-up date ");
            // Fill in booking details
            System.out.println("Filling in booking details for pick-up date: " + pickUpDate + ", return date: " + returnDate);
            CarDetailsPage carDetailsPage = new CarDetailsPage();

            List<String> carDetails = new ArrayList<>();
            carDetails.add(pickUpDate);
            carDetails.add(returnDate);
            carDetails.add(childSeat);
            carDetails.add(babyChair);
            carDetails.add(GPS);
            carDetails.add(Trailer);
            carDetails.add(RoofRack);

            carDetailsPage.fillBookingDetails(carDetails);

            Hooks.extentTest.pass("Step passed: User fills in the car booking details");
        } catch (Exception e) {
            Utils.Capture.screenShot("FillingDateRange");
            Hooks.extentTest.addScreenCaptureFromPath("../ScreenShots/" + "FillingDateRange" + ".png");
            Hooks.extentTest.fail("Step failed: User fills in the car booking details");
            throw e;
        }
    }

    @When("the user fills in the booking order details with first name {string}, last name {string}, email {string}, phone {string}, address {string}, city {string}, state {string}, zip {string} and additional info {string}")
    public void the_user_fills_in_the_booking_order_details_with_first_name_last_name_email_phone_address_city_state_zip_and_additional_info(
            String firstName, String lastName, String email, String phone, String address, String city, String state, String zip, String additionalInfo) throws Exception {
        try {
            // Fill in the booking order details
            System.out.println("Filling in booking order details for: " + firstName + " " + lastName);
            BookingOrderPage bookingOrderPage = new BookingOrderPage();

            List<String> bookingDetails = new ArrayList<>();
            bookingDetails.add(firstName);
            bookingDetails.add(lastName);
            bookingDetails.add(email);
            bookingDetails.add(phone);
            bookingDetails.add(address);
            bookingDetails.add(city);
            bookingDetails.add(state);
            bookingDetails.add(zip);
            bookingDetails.add(additionalInfo);

            bookingOrderPage.fillBookingOrderDetails(bookingDetails);

            Hooks.extentTest.info("User fills in the booking order details for " + firstName + " " + lastName);
            
            Hooks.extentTest.pass("Step passed: User fills in the booking order details");
        } catch (Exception e) {
            Utils.Capture.screenShot("FillingBookingDetails");
            Hooks.extentTest.addScreenCaptureFromPath("../ScreenShots/" + "FillingBookingDetails" + ".png");
            Hooks.extentTest.fail("Step failed: User fills in the booking order details");
            throw e;
        }
    }

    @And("the user places the order {string}")
    public void theUserPlacesTheOrder(String coupon) throws Exception {
        try {
            Hooks.extentTest.info("User places the order.");
            // Placing the order
            System.out.println("Placing the booking order");
            BookingOrderPage bookingOrderPage = new BookingOrderPage();
            bookingOrderPage.placeOrder(coupon);


            Hooks.extentTest.pass("Step passed: User places the order.");
        } catch (Exception e) {
            Utils.Capture.screenShot("PlacingOrder");
            Hooks.extentTest.addScreenCaptureFromPath("../ScreenShots/" + "PlacingOrder" + ".png");
            Hooks.extentTest.fail("Step failed: User places the order." );
            throw e;
        }
    }

    @Then("the car booking should be successfully placed")
    public void the_car_booking_should_be_successfully_placed() throws Exception {
            // Verify booking confirmation or order placement success
            System.out.println("Verifying booking success...");
       }
}
