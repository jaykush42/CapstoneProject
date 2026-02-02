package Locators;

import Base.Browser;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePageObjects extends Browser {

    public HomePageObjects(){
        PageFactory.initElements(driver,this);
    }
    @FindBy(xpath = "//a[@href='/']")
    public WebElement homeLogoElement;

    @FindBy(tagName = "img")
    public WebElement homePageImg;

  //  @FindBy(xpath = "//a[@href='/cars']")
    @FindBy(linkText = "Cars")
    public WebElement carsButton;

    @FindBy(xpath = "//button[text()='User Login']")
    public WebElement userLoginButton;

    @FindBy(xpath = "//button[text()='Host Login']")
    public WebElement hostLoginButton;

}
