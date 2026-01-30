package Utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import java.time.Duration;

import static Base.Browser.driver;
import static Base.Browser.wait;

public class Scroll {

    public static void scrollTo(WebElement element)
    {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].scrollIntoView(true);", element);

    }
}
