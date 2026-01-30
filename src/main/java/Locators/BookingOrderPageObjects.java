package Locators;

import Base.Browser;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BookingOrderPageObjects extends Browser {

        public BookingOrderPageObjects() {
            PageFactory.initElements(driver, this);
        }

        @FindBy(name = "firstName")
        public WebElement firstName;

        @FindBy(name = "lastName")
        public WebElement lastName;

        @FindBy(name = "email")
        public WebElement email;

        @FindBy(name = "phone")
        public WebElement phone;

        @FindBy(name = "address")
        public WebElement address;

        @FindBy(name = "city")
        public WebElement city;

        @FindBy(name = "state")
        public WebElement state;

        @FindBy(name = "zip")
        public WebElement zip;

    // Locator for the "Additional Information" textarea
    @FindBy(css = ".additional-information textarea")
    public WebElement additionalInformationTextarea;

    // Locator for the "Coupon Code" text input
    @FindBy(css = ".coupon-code input[type='text']")
    public WebElement couponCodeInput;

    // Locator for the "Apply Coupon" button
    @FindBy(css = ".coupon-code button")
    public WebElement applyCouponButton;

    // Locator for the "Place Order" button
    @FindBy(css = ".order-summary .place-order")
    public WebElement placeOrderButton;

    // Locator for the product name in the order summary
    @FindBy(css = ".order-summary .order-details b")
    public WebElement productName;

    // Locator for the "Check In" date
    @FindBy(xpath = "//p[strong[text()='Check In:']]")
    public WebElement checkInDate;

    // Locator for the "Check Out" date
    @FindBy(xpath = "//p[strong[text()='Check Out:']]")
    public WebElement checkOutDate;

    // Locator for the "Subtotal" value
    @FindBy(xpath = "//p[strong[text()='Subtotal:']]")
    public WebElement subtotal;

    // Locator for the "Discount" value
    @FindBy(xpath = "//p[strong[text()='Discount:']]")
    public WebElement discount;

    // Locator for the "Total" value
    @FindBy(css = ".order-summary .order-details .fw-bold")
    public WebElement total;

}
