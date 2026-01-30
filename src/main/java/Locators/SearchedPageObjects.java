package Locators;

import Base.Browser;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class SearchedPageObjects extends Browser {

    public SearchedPageObjects(){
        PageFactory.initElements(driver, this);
    }

    @FindAll(@FindBy(xpath = "//div[@class='row']/div"))
    public List<WebElement> carList;

}
