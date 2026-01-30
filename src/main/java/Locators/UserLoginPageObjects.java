package Locators;

import Base.Browser;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UserLoginPageObjects extends Browser {
    public UserLoginPageObjects(){
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//h2[text()='User Login']")
    public WebElement loginHeading;

    @FindBy(name = "email")
    public WebElement emailInput;

    @FindBy(name = "password")
    public WebElement passwordInput;

    @FindBy(xpath = "//button[@type='submit']")
    public WebElement submitButton;

}
