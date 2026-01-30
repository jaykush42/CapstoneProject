package Pages;

import Base.Browser;
import Locators.UserLoginPageObjects;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class UserLoginPage extends Browser {

    UserLoginPageObjects userLoginPageObjects;

    public UserLoginPage(){
        userLoginPageObjects = new UserLoginPageObjects();
    }

    public void login(String email, String password){
        wait.until(ExpectedConditions.visibilityOf(userLoginPageObjects.loginHeading));
        userLoginPageObjects.emailInput.click();
        userLoginPageObjects.emailInput.sendKeys(email);

        userLoginPageObjects.passwordInput.click();
        userLoginPageObjects.passwordInput.sendKeys(password);

        userLoginPageObjects.submitButton.click();
    }

}
