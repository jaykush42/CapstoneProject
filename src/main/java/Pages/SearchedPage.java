package Pages;

import Base.Browser;
import Locators.SearchedPageObjects;
import Utils.Scroll;
import Utils.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SearchedPage extends Browser {

    SearchedPageObjects searchedPageObjects;

    public SearchedPage() {
        searchedPageObjects = new SearchedPageObjects();
    }



    public void selectCar(String carDetails) {
        carDetails = carDetails.replace("?", "₹");
        System.out.println("Searching car "+ carDetails);
        WebDriverWait specificWait = new WebDriverWait(driver, Duration.ofSeconds(90));

        specificWait.until(ExpectedConditions.visibilityOfAllElements(searchedPageObjects.carList));
        List<WebElement> carList = searchedPageObjects.carList;
        System.out.println("Car List: "+ carList.size());
        for (WebElement carElement : carList) {

            String carText = carElement.getText();

            String pattern = "([A-Za-z\\s]+)\\n(\\d{4})\\n.*\\n.*\\n(₹\\d+/\\w+)";
            Pattern compiledPattern = Pattern.compile(pattern);
            Matcher matcher = compiledPattern.matcher(carText);


            if (matcher.find()) {

                String carName = matcher.group(1).trim();
                String year = matcher.group(2);
                String price = matcher.group(3);

                String extractedDetails = carName + " " + year + " " + price;


                if (extractedDetails.contains(carDetails)) {
                    System.out.println("Car found: " + extractedDetails);
                    Scroll.scrollTo(carElement.findElement(By.tagName("img")));
                    carElement.findElement(By.tagName("img")).click();
                    break;
                }
            }
        }


    }
}
