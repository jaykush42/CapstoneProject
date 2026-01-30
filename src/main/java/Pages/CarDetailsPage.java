package Pages;

import Locators.CarDetailsPageObjects;
import Utils.Scroll;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

import static Base.Browser.wait;

public class CarDetailsPage {

    CarDetailsPageObjects carDetailsPageObjects;

    public CarDetailsPage() {
        carDetailsPageObjects = new CarDetailsPageObjects();
    }


    public void fillBookingDetails(List<String> bookingDetails) {
        wait.until(new ExpectedCondition<Boolean>() {
            public Boolean apply(WebDriver driver) {
                String carName = carDetailsPageObjects.selectedCarName.getText();
                return !carName.equalsIgnoreCase("()");
            }
        });

        carDetailsPageObjects.pickUpDate.sendKeys(bookingDetails.get(0));
        carDetailsPageObjects.returnDate.sendKeys(bookingDetails.get(1));

        if (bookingDetails.get(2).equalsIgnoreCase("true"))
        {
            Scroll.scrollTo(carDetailsPageObjects.childSeatCheckbox);
            wait.until(ExpectedConditions.elementToBeClickable(carDetailsPageObjects.childSeatCheckbox));
            carDetailsPageObjects.childSeatCheckbox.click();
        }

        if (bookingDetails.get(3).equalsIgnoreCase("true")) {
            Scroll.scrollTo(carDetailsPageObjects.babyChairCheckbox);
            wait.until(ExpectedConditions.elementToBeClickable(carDetailsPageObjects.babyChairCheckbox));
            carDetailsPageObjects.babyChairCheckbox.click();
        }

        if (bookingDetails.get(4).equalsIgnoreCase("true")) {
            Scroll.scrollTo(carDetailsPageObjects.gpsCheckbox);
            wait.until(ExpectedConditions.elementToBeClickable(carDetailsPageObjects.gpsCheckbox));
            carDetailsPageObjects.gpsCheckbox.click();
        }

        if (bookingDetails.get(5).equalsIgnoreCase("true")) {
            Scroll.scrollTo(carDetailsPageObjects.trailerCheckbox);
            wait.until(ExpectedConditions.elementToBeClickable(carDetailsPageObjects.trailerCheckbox));
            carDetailsPageObjects.trailerCheckbox.click();
        }

        if (bookingDetails.get(6).equalsIgnoreCase("true")) {
            Scroll.scrollTo(carDetailsPageObjects.roofRackCheckbox);
            wait.until(ExpectedConditions.elementToBeClickable(carDetailsPageObjects.roofRackCheckbox));
            carDetailsPageObjects.roofRackCheckbox.click();
        }

        // Clicking Rent Now
        Scroll.scrollTo(carDetailsPageObjects.rentNowButton);
        wait.until(new ExpectedCondition<Boolean>() {
            public Boolean apply(WebDriver driver) {
                String priceText = carDetailsPageObjects.totalPrice.getText();
                return !priceText.endsWith("₹NaN");
            }
        });

        wait.until(ExpectedConditions.elementToBeClickable(carDetailsPageObjects.rentNowButton));
        carDetailsPageObjects.rentNowButton.click();

    }


}
