package Pages;

import Locators.BookingOrderPageObjects;
import Utils.Scroll;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import static Base.Browser.driver;
import static Base.Browser.wait;

public class BookingOrderPage {

    BookingOrderPageObjects bookingOrderPageObjects;

    public BookingOrderPage(){
        bookingOrderPageObjects = new BookingOrderPageObjects();
    }

    public void fillBookingOrderDetails(List<String> bookingDetails){
        if(bookingDetails.get(0)!=null) {
            bookingOrderPageObjects.firstName.clear();
            bookingOrderPageObjects.firstName.sendKeys(bookingDetails.get(0)); // First Name
        }
        bookingOrderPageObjects.lastName.sendKeys(bookingDetails.get(1));  // Last Name

        if(bookingDetails.get(2)!=null) {
            bookingOrderPageObjects.email.clear();
            bookingOrderPageObjects.email.sendKeys(bookingDetails.get(2));     // Email
        }
        if(bookingDetails.get(3)!=null) {
            bookingOrderPageObjects.phone.clear();
            bookingOrderPageObjects.phone.sendKeys(bookingDetails.get(3));     // Phone
        }

        bookingOrderPageObjects.address.sendKeys(bookingDetails.get(4));   // Address

        if(bookingDetails.get(4)!=null) {
            bookingOrderPageObjects.city.clear();
            bookingOrderPageObjects.city.sendKeys(bookingDetails.get(5));      // City
        }

        Scroll.scrollTo(bookingOrderPageObjects.state);
        bookingOrderPageObjects.state.sendKeys(bookingDetails.get(6));     // State
        bookingOrderPageObjects.zip.sendKeys(bookingDetails.get(7));       // Zip Code

        if(bookingDetails.size()>8)
        {
            addAdditionalInformation(bookingDetails.get(8));
        }

    }

    // Method to fill the "Additional Information" textarea
    public void addAdditionalInformation(String info) {
        Scroll.scrollTo(bookingOrderPageObjects.additionalInformationTextarea);
        bookingOrderPageObjects.additionalInformationTextarea.sendKeys(info);
    }

    // Method to apply a coupon code
    public void applyCoupon(String couponCode) {
        Scroll.scrollTo(bookingOrderPageObjects.couponCodeInput);
        bookingOrderPageObjects.couponCodeInput.sendKeys(couponCode);
        Scroll.scrollTo(bookingOrderPageObjects.applyCouponButton);
        wait.until(ExpectedConditions.elementToBeClickable(bookingOrderPageObjects.applyCouponButton));
        bookingOrderPageObjects.applyCouponButton.click();
    }

    // Method to click on the "Place Order" button
    public void placeOrder(String coupon) {
        applyCoupon(coupon);
        Scroll.scrollTo(bookingOrderPageObjects.placeOrderButton);
        wait.until(ExpectedConditions.elementToBeClickable(bookingOrderPageObjects.placeOrderButton));
        bookingOrderPageObjects.placeOrderButton.click();
    }



}
