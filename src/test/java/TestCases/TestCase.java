package TestCases;

import Base.Browser;
import Pages.*;
import Utils.Utility;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;


public class TestCase {

    @Test
    public void testEndToEndFollow() throws Exception {
        Browser.openBrowser();
        Browser.navigate();

        HomePage homePage = new HomePage();

        homePage.clickOnUserLoginButton();

        UserLoginPage userLoginPage = new UserLoginPage();

        String email = Utility.properties("email");
        String password = Utility.properties("password");

        userLoginPage.login(email,password);

        SearchedPage searchedPage = new SearchedPage();

        String carName = Utility.properties("carName");

        String carYear = Utility.properties("carYear");

        String carPrice = Utility.properties("carPrice");

        String selectCar = carName + " " + carYear + " " + carPrice;

        searchedPage.selectCar(selectCar);

        CarDetailsPage carDetailsPage = new CarDetailsPage();

        List<String> carDetails = new ArrayList<>();
        carDetails.add(Utility.properties("pickUpDate"));
        carDetails.add(Utility.properties("returnDate"));
        carDetails.add(Utility.properties("childSeat"));
        carDetails.add(Utility.properties("babyChair"));
        carDetails.add(Utility.properties("GPS"));
        carDetails.add(Utility.properties("Trailer"));
        carDetails.add(Utility.properties("RoofRack"));


        carDetailsPage.fillBookingDetails(carDetails);

        // Booking the Car
        List<String> bookingDetails = new ArrayList<>();

        bookingDetails.add(Utility.properties("firstName"));
        bookingDetails.add(Utility.properties("lastName"));
        bookingDetails.add(Utility.properties("email"));
        bookingDetails.add(Utility.properties("phone"));
        bookingDetails.add(Utility.properties("address"));
        bookingDetails.add(Utility.properties("city"));
        bookingDetails.add(Utility.properties("state"));
        bookingDetails.add(Utility.properties("zip"));

        bookingDetails.add(Utility.properties("additionalInfo"));
        BookingOrderPage bookingOrderPage = new BookingOrderPage();

        bookingOrderPage.fillBookingOrderDetails(bookingDetails);

        String coupon = Utility.properties("coupon");
        bookingOrderPage.placeOrder(coupon);
    }
}
