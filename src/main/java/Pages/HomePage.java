package Pages;

import Base.Browser;
import Locators.HomePageObjects;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends Browser {
    HomePageObjects homePageObjects;

    public HomePage() {
        homePageObjects = new HomePageObjects();
    }

    public void verifyHomeLogo(){
        wait.until(ExpectedConditions.visibilityOf(homePageObjects.homeLogoElement));
        wait.until(ExpectedConditions.visibilityOf(homePageObjects.homePageImg));
    }

    public void clickOnCarsButton(){
        wait.until(ExpectedConditions.visibilityOf(homePageObjects.carsButton));
        homePageObjects.carsButton.click();
    }

    public void clickOnUserLoginButton(){
        verifyHomeLogo();
        homePageObjects.userLoginButton.click();
    }

}
