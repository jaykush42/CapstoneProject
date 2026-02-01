package TestCases;

import Base.Browser;
import Pages.*;
import Utils.ConfigFileReader;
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

        String email = ConfigFileReader.properties("email");
        String password = ConfigFileReader.properties("password");

        userLoginPage.login(email,password);

        SearchedPage searchedPage = new SearchedPage();

        String carName = ConfigFileReader.properties("carName");

        String carYear = ConfigFileReader.properties("carYear");

        String carPrice = ConfigFileReader.properties("carPrice");

        String selectCar = carName + " " + carYear + " " + carPrice;

        searchedPage.selectCar(selectCar);

        CarDetailsPage carDetailsPage = new CarDetailsPage();

        List<String> carDetails = new ArrayList<>();
        carDetails.add(ConfigFileReader.properties("pickUpDate"));
        carDetails.add(ConfigFileReader.properties("returnDate"));
        carDetails.add(ConfigFileReader.properties("childSeat"));
        carDetails.add(ConfigFileReader.properties("babyChair"));
        carDetails.add(ConfigFileReader.properties("GPS"));
        carDetails.add(ConfigFileReader.properties("Trailer"));
        carDetails.add(ConfigFileReader.properties("RoofRack"));


        carDetailsPage.fillBookingDetails(carDetails);

        // Booking the Car
        List<String> bookingDetails = new ArrayList<>();

        bookingDetails.add(ConfigFileReader.properties("firstName"));
        bookingDetails.add(ConfigFileReader.properties("lastName"));
        bookingDetails.add(ConfigFileReader.properties("email"));
        bookingDetails.add(ConfigFileReader.properties("phone"));
        bookingDetails.add(ConfigFileReader.properties("address"));
        bookingDetails.add(ConfigFileReader.properties("city"));
        bookingDetails.add(ConfigFileReader.properties("state"));
        bookingDetails.add(ConfigFileReader.properties("zip"));

        bookingDetails.add(ConfigFileReader.properties("additionalInfo"));
        BookingOrderPage bookingOrderPage = new BookingOrderPage();

        bookingOrderPage.fillBookingOrderDetails(bookingDetails);

        String coupon = ConfigFileReader.properties("coupon");
        bookingOrderPage.placeOrder(coupon);
    }
}
