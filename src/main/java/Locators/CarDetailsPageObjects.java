package Locators;

import Base.Browser;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CarDetailsPageObjects extends Browser {

    public CarDetailsPageObjects(){
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//h3[@class=\"fw-bold\"]")
    public WebElement selectedCarName;

        // Locator for the Pick-Up date field
        @FindBy(xpath = "//label[contains(text(), 'Pick-Up')]/following-sibling::input")
        public WebElement pickUpDate;

        // Locator for the Return date field
        @FindBy(xpath = "//label[contains(text(), 'Return')]/following-sibling::input")
        public WebElement returnDate;

        // Locator for the Child seat checkbox
        @FindBy(id="Child seat")
        public WebElement childSeatCheckbox;

        // Locator for the Baby chair checkbox
        @FindBy(id="Baby chair")
        public WebElement babyChairCheckbox;

        // Locator for the GPS checkbox
        @FindBy(id ="GPS")
        public WebElement gpsCheckbox;

        // Locator for the Trailer checkbox
        @FindBy(id = "Trailer")
        public WebElement trailerCheckbox;

        // Locator for the Roof rack checkbox
        @FindBy(id="Roof rack")
        public WebElement roofRackCheckbox;

        // Locator for the Total price display
        @FindBy(tagName = "h6")
        public WebElement totalPrice;

        // Locator for the Rent Now button
        @FindBy(xpath = "//button[@type='button' and text()='Rent Now']")
        public WebElement rentNowButton;
    }

